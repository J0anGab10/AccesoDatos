package org.example;

import jakarta.persistence.*;

/**
 * ═══════════════════════════════════════════════════════════════════════════
 * App.java - GESTIÓN DE PERSISTENCIA DE CLIENTES CON JPA E HIBERNATE
 * ═══════════════════════════════════════════════════════════════════════════
 */
public class App {

    // EntityManagerFactory: fábrica que crea EntityManagers (UNA por aplicación).
    // Se crea al principio del main, leyendo el fichero 'persistence.xml'
    // y buscando la unidad de persistencia "default".
    private static EntityManagerFactory emf;

    /**
     * ═══════════════════════════════════════════════════════════════════
     * MÉTODO MAIN - PUNTO DE ENTRADA DEL PROGRAMA
     * ═══════════════════════════════════════════════════════════════════
     */
    public static void main(String[] args) {
        System.out.println("=== INICIO DE LA APLICACIÓN DE GESTIÓN DE CLIENTES PARA EL EXAMEN ===\n");

        emf = Persistence.createEntityManagerFactory("default");

        try {

            // ═════════════════════════════════════════════════════════
            // APARTADO A: INSERTAR UN NUEVO CLIENTE
            // ═════════════════════════════════════════════════════════
            InsertarNuevoCliente();

            // ═════════════════════════════════════════════════════════
            // APARTADO B: CONSULTAR UN CLIENTE EXISTENTE
            // ═════════════════════════════════════════════════════════
            ConsultarClienteExistente();

            // ═════════════════════════════════════════════════════════
            // APARTADO C: MODIFICAR UN CLIENTE EXISTENTE
            // ═════════════════════════════════════════════════════════
            ModificarClienteExistente();

            // ═════════════════════════════════════════════════════════
            // APARTADO D: ELIMINAR UN CLIENTE EXISTENTE
            // ═════════════════════════════════════════════════════════
            EliminarClienteExistente();

            // ═════════════════════════════════════════════════════════
            // APARTADO E: CONSULTA JPQL DE CLIENTES POR CÓDIGO POSTAL
            // ═════════════════════════════════════════════════════════
            ConsultarClientesPorCP();

        } catch (Exception e) {
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cerramos la factoría al finalizar la aplicación
            emf.close();
            System.out.println("\n=== FIN DE LA APLICACIÓN ===");
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * IMPLEMENTACIÓN DE LOS MÉTODOS DEL EXAMEN
     * En cada método: crea tu propio EntityManager con emf.createEntityManager()
     * y ciérralo al terminar.
     * ═══════════════════════════════════════════════════════════════════
     */

    private static void InsertarNuevoCliente() {
        // TODO: Implementar apartado A
    }

    private static void ConsultarClienteExistente() {
        // TODO: Implementar apartado B
    }

    private static void ModificarClienteExistente() {
        // TODO: Implementar apartado C
    }

    private static void EliminarClienteExistente() {
        // TODO: Implementar apartado D
    }

    private static void ConsultarClientesPorCP() {
        // TODO: Implementar apartado E
    }
}
