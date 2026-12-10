package es.ies.incidencias;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

public class Application extends javafx.application.Application {

    // Carga la vista inicial aplicando el idioma por defecto (espanol)
    @Override
    public void start(Stage stage) throws IOException {
        Locale locale = Locale.of("es");
        String rutaBundle = getClass().getPackageName() + ".mensajes";
        ResourceBundle bundle = ResourceBundle.getBundle(rutaBundle, locale);

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("vista_incidencias.fxml"), bundle);
        Scene scene = new Scene(fxmlLoader.load(), 800, 550);
        stage.setTitle(bundle.getString("app.titulo"));
        stage.setScene(scene);
        stage.show();
    }

    // Arranca la aplicacion
    public static void main(String[] args) {
        launch();
    }
}