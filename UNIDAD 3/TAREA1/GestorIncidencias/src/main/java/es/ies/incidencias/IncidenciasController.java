package es.ies.incidencias;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.text.MessageFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class IncidenciasController {

    // Registro sencillo para conservar incidencias al cambiar de idioma
    private static class IncidenciaItem {
        final String hora;
        String equipo;
        int indiceCategoria;
        int nivelUrgencia; // 0 = baja, 1 = media, 2 = alta
        String descripcion;

        IncidenciaItem(String hora, String equipo, int indiceCategoria, int nivelUrgencia, String descripcion) {
            this.hora = hora;
            this.equipo = equipo;
            this.indiceCategoria = indiceCategoria;
            this.nivelUrgencia = nivelUrgencia;
            this.descripcion = descripcion;
        }
    }

    private static final List<IncidenciaItem> incidenciasGuardadas = new ArrayList<>();

    // Inyectado automaticamente por FXMLLoader si se pasa el ResourceBundle
    @FXML
    private ResourceBundle resources;

    @FXML
    private BorderPane panelRaiz;

    @FXML
    private ToggleGroup grupoUrgencia;

    @FXML
    private Label lblContador;

    @FXML
    private TextField txtEquipo;

    @FXML
    private ComboBox<String> cmbCategoria;

    @FXML
    private RadioButton rbBaja;

    @FXML
    private RadioButton rbMedia;

    @FXML
    private RadioButton rbAlta;

    @FXML
    private TextArea txtDescripcion;

    @FXML
    private Button btnRegistrar;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnResolverTodas;

    @FXML
    private VBox vboxIncidencias;

    // Indice de la incidencia en edicion (-1 si se esta creando una nueva)
    private int indiceEnEdicion = -1;

    // Inicializa categorias, seleccion por defecto, accesibilidad, atajos y tarjetas
    @FXML
    public void initialize() {
        cargarCategorias();
        cmbCategoria.getSelectionModel().selectFirst();
        rbBaja.setSelected(true);

        configurarListenersValidacion();
        configurarTooltip();
        configurarAceleradoresEscena();
        repintarIncidencias();

        // Coloca el foco inicial en el primer campo de texto al abrir la ventana
        Platform.runLater(() -> txtEquipo.requestFocus());
    }

    // Limpia la clase de error cuando el usuario empieza a escribir
    private void configurarListenersValidacion() {
        txtEquipo.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.trim().isEmpty()) {
                txtEquipo.getStyleClass().remove("campo-error");
            }
        });

        txtDescripcion.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.trim().isEmpty()) {
                txtDescripcion.getStyleClass().remove("campo-error");
            }
        });
    }

    // Instala un Tooltip con retardo rapido (300 ms) en el boton de registrar
    private void configurarTooltip() {
        Tooltip tooltipRegistrar = new Tooltip(resources.getString("tooltip.registrar"));
        tooltipRegistrar.setShowDelay(Duration.millis(300));
        tooltipRegistrar.setShowDuration(Duration.seconds(8));
        btnRegistrar.setTooltip(tooltipRegistrar);
    }

    // Registra aceleradores globales usando SHORTCUT_DOWN en la escena cuando este disponible
    private void configurarAceleradoresEscena() {
        panelRaiz.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                KeyCombination atajoGuardar = new KeyCodeCombination(KeyCode.S, KeyCombination.SHORTCUT_DOWN);
                KeyCombination atajoNueva = new KeyCodeCombination(KeyCode.N, KeyCombination.SHORTCUT_DOWN);

                newScene.getAccelerators().put(atajoGuardar, this::registrarIncidencia);
                newScene.getAccelerators().put(atajoNueva, () -> {
                    limpiarFormulario();
                    Platform.runLater(() -> txtEquipo.requestFocus());
                });
            }
        });
    }

    // Carga las opciones del ComboBox segun el idioma activo
    private void cargarCategorias() {
        cmbCategoria.setItems(FXCollections.observableArrayList(
                resources.getString("cat.hardware"),
                resources.getString("cat.software"),
                resources.getString("cat.red")
        ));
    }

    // Valida los campos y guarda o actualiza una incidencia
    @FXML
    private void registrarIncidencia() {
        String equipo = txtEquipo.getText().trim();
        String descripcion = txtDescripcion.getText().trim();

        boolean equipoVacio = equipo.isEmpty();
        boolean descripcionVacia = descripcion.isEmpty();

        txtEquipo.getStyleClass().remove("campo-error");
        txtDescripcion.getStyleClass().remove("campo-error");

        if (equipoVacio || descripcionVacia) {
            if (equipoVacio) {
                txtEquipo.getStyleClass().add("campo-error");
            }
            if (descripcionVacia) {
                txtDescripcion.getStyleClass().add("campo-error");
            }

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle(resources.getString("alerta.aviso.titulo"));
            alerta.setHeaderText(resources.getString("alerta.aviso.cabecera"));
            alerta.setContentText(resources.getString("alerta.aviso.texto"));
            alerta.showAndWait();

            if (equipoVacio) {
                Platform.runLater(() -> txtEquipo.requestFocus());
            } else {
                Platform.runLater(() -> txtDescripcion.requestFocus());
            }
            return;
        }

        int indiceCategoria = cmbCategoria.getSelectionModel().getSelectedIndex();
        if (indiceCategoria < 0) {
            indiceCategoria = 0;
        }

        int nivelUrgencia = 0;
        if (rbAlta.isSelected()) {
            nivelUrgencia = 2;
        } else if (rbMedia.isSelected()) {
            nivelUrgencia = 1;
        }

        if (indiceEnEdicion >= 0 && indiceEnEdicion < incidenciasGuardadas.size()) {
            IncidenciaItem existente = incidenciasGuardadas.get(indiceEnEdicion);
            existente.equipo = equipo;
            existente.indiceCategoria = indiceCategoria;
            existente.nivelUrgencia = nivelUrgencia;
            existente.descripcion = descripcion;
            indiceEnEdicion = -1;
        } else {
            String hora = LocalTime.now().toString().substring(0, 5);
            IncidenciaItem item = new IncidenciaItem(hora, equipo, indiceCategoria, nivelUrgencia, descripcion);
            incidenciasGuardadas.add(item);
        }

        repintarIncidencias();
        limpiarFormulario();
    }

    // Carga una incidencia existente en el formulario para editarla
    private void cargarIncidenciaParaEditar(int indice) {
        if (indice < 0 || indice >= incidenciasGuardadas.size()) {
            return;
        }

        IncidenciaItem item = incidenciasGuardadas.get(indice);
        indiceEnEdicion = indice;

        txtEquipo.setText(item.equipo);
        txtDescripcion.setText(item.descripcion);

        if (item.indiceCategoria >= 0 && item.indiceCategoria < cmbCategoria.getItems().size()) {
            cmbCategoria.getSelectionModel().select(item.indiceCategoria);
        }

        if (item.nivelUrgencia == 2) {
            rbAlta.setSelected(true);
        } else if (item.nivelUrgencia == 1) {
            rbMedia.setSelected(true);
        } else {
            rbBaja.setSelected(true);
        }

        limpiarEstilosError();
        Platform.runLater(() -> txtEquipo.requestFocus());
    }

    // Pide confirmacion antes de eliminar una incidencia concreta
    private void confirmarYEliminarIncidencia(IncidenciaItem item) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle(resources.getString("alerta.eliminar.titulo"));
        alerta.setHeaderText(resources.getString("alerta.eliminar.cabecera"));
        alerta.setContentText(MessageFormat.format(
                resources.getString("alerta.eliminar.texto"),
                item.equipo
        ));

        if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            incidenciasGuardadas.remove(item);
            if (indiceEnEdicion >= incidenciasGuardadas.size()) {
                indiceEnEdicion = -1;
            }
            repintarIncidencias();
        }
    }

    // Crea el menu contextual (Editar / Eliminar) para cada tarjeta
    private ContextMenu crearMenuContextualTarjeta(IncidenciaItem item, int indice) {
        ContextMenu contextMenu = new ContextMenu();

        MenuItem itemEditar = new MenuItem(resources.getString("menu.ctx.editar"));
        itemEditar.setOnAction(e -> cargarIncidenciaParaEditar(indice));

        MenuItem itemEliminar = new MenuItem(resources.getString("menu.ctx.eliminar"));
        itemEliminar.setOnAction(e -> confirmarYEliminarIncidencia(item));

        contextMenu.getItems().addAll(itemEditar, itemEliminar);
        return contextMenu;
    }

    // Reconstruye las tarjetas visuales de la lista inferior
    private void repintarIncidencias() {
        vboxIncidencias.getChildren().clear();

        List<String> categorias = cmbCategoria.getItems();

        for (int i = 0; i < incidenciasGuardadas.size(); i++) {
            IncidenciaItem item = incidenciasGuardadas.get(i);
            final int indiceActual = i;

            String nombreCategoria = (item.indiceCategoria >= 0 && item.indiceCategoria < categorias.size())
                    ? categorias.get(item.indiceCategoria)
                    : "";

            String textoUrgencia;
            String estiloTarjeta;

            if (item.nivelUrgencia == 2) {
                textoUrgencia = resources.getString("rb.alta");
                estiloTarjeta = "-fx-background-color: #f8d7da; -fx-border-color: #dc3545;";
            } else if (item.nivelUrgencia == 1) {
                textoUrgencia = resources.getString("rb.media");
                estiloTarjeta = "-fx-background-color: #fff3cd; -fx-border-color: #ffc107;";
            } else {
                textoUrgencia = resources.getString("rb.baja");
                estiloTarjeta = "-fx-background-color: #d4edda; -fx-border-color: #28a745;";
            }

            HBox tarjeta = new HBox(15.0);
            tarjeta.setPadding(new Insets(10.0));
            tarjeta.setStyle(estiloTarjeta);
            tarjeta.setFocusTraversable(true);

            String textoTarjeta = MessageFormat.format(
                    resources.getString("card.formato"),
                    item.hora,
                    item.equipo,
                    nombreCategoria,
                    resources.getString("card.urgencia"),
                    textoUrgencia,
                    item.descripcion
            );

            Label lblDatos = new Label(textoTarjeta);
            lblDatos.setPrefWidth(620.0);
            lblDatos.setWrapText(true);
            lblDatos.setAccessibleText(textoTarjeta);

            Button btnResolver = new Button(resources.getString("btn.resolver"));
            btnResolver.setOnAction(e -> confirmarYEliminarIncidencia(item));

            ContextMenu menuContextual = crearMenuContextualTarjeta(item, indiceActual);
            tarjeta.setOnContextMenuRequested(evento -> {
                menuContextual.show(tarjeta, evento.getScreenX(), evento.getScreenY());
                evento.consume();
            });

            tarjeta.getChildren().addAll(lblDatos, btnResolver);
            vboxIncidencias.getChildren().add(tarjeta);
        }

        actualizarContador();
    }

    // Quita la clase CSS de error de los campos del formulario
    private void limpiarEstilosError() {
        txtEquipo.getStyleClass().remove("campo-error");
        txtDescripcion.getStyleClass().remove("campo-error");
    }

    // Restaura los valores por defecto del formulario
    @FXML
    private void limpiarFormulario() {
        txtEquipo.clear();
        txtDescripcion.clear();
        cmbCategoria.getSelectionModel().selectFirst();
        rbBaja.setSelected(true);
        indiceEnEdicion = -1;
        limpiarEstilosError();
    }

    // Pide confirmacion y elimina todas las incidencias abiertas
    @FXML
    private void resolverTodas() {
        if (incidenciasGuardadas.isEmpty()) {
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle(resources.getString("alerta.confirmar.titulo"));
        alerta.setHeaderText(resources.getString("alerta.confirmar.cabecera"));
        alerta.setContentText(resources.getString("alerta.confirmar.texto"));

        if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            incidenciasGuardadas.clear();
            indiceEnEdicion = -1;
            repintarIncidencias();
        }
    }

    // Actualiza el contador de incidencias abiertas
    private void actualizarContador() {
        String patron = resources.getString("lbl.contador");
        lblContador.setText(MessageFormat.format(patron, incidenciasGuardadas.size()));
    }

    // Cambia el idioma de la aplicacion a espanol
    @FXML
    private void cambiarAEspanol() {
        recargarIdioma(Locale.of("es"));
    }

    // Cambia el idioma de la aplicacion a ingles
    @FXML
    private void cambiarAIngles() {
        recargarIdioma(Locale.of("en"));
    }

    // Cierra la aplicacion desde el menu Archivo
    @FXML
    private void salir() {
        Stage stage = (Stage) lblContador.getScene().getWindow();
        stage.close();
    }

    // Recarga la raiz de la escena con el nuevo ResourceBundle sin perder los datos
    private void recargarIdioma(Locale nuevoLocale) {
        try {
            String rutaBundle = getClass().getPackageName() + ".mensajes";
            ResourceBundle bundle = ResourceBundle.getBundle(rutaBundle, nuevoLocale);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("vista_incidencias.fxml"), bundle);
            Parent nuevaRaiz = loader.load();

            Stage stage = (Stage) lblContador.getScene().getWindow();
            Scene escenaActual = stage.getScene();
            stage.setTitle(bundle.getString("app.titulo"));
            if (escenaActual != null) {
                escenaActual.setRoot(nuevaRaiz);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}