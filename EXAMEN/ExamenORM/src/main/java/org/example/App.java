package org.example;

import jakarta.persistence.*;

import java.util.List;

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
            InsertarNuevoCliente("96878083K", "OLIVARES", "30510");

            // ═════════════════════════════════════════════════════════
            // APARTADO B: CONSULTAR UN CLIENTE EXISTENTE
            // ═════════════════════════════════════════════════════════
            ConsultarClienteExistente("96878083K");

            // ═════════════════════════════════════════════════════════
            // APARTADO C: MODIFICAR UN CLIENTE EXISTENTE
            // ═════════════════════════════════════════════════════════
            ModificarClienteExistente("96878083K");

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

    private static void InsertarNuevoCliente(String DNI, String apellidos, String CP) {
        // TODO: Implementar apartado A
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Cliente cliente1 = em.find(Cliente.class,617478396);

        Cliente nueva = new Cliente();
        nueva.setDni(DNI);
        nueva.setApellidos(apellidos);
        nueva.setCp(CP);

        em.persist(nueva);

        em.getTransaction().commit();

        System.out.println("Insertada: " + nueva);
        em.close();
    }

    private static void ConsultarClienteExistente(String DNI) {
        // TODO: Implementar apartado B
        EntityManager em = emf.createEntityManager();

        Cliente llamada = em.find(Cliente.class, DNI);
        if (llamada != null) {
            List<Cliente> lista = em.createQuery(
                    "SELECT l FROM Cliente l", Cliente.class).getResultList();

            System.out.println("== INFORMACIÓN CLIENTE ");
            System.out.println("DNI: " + llamada.getDni());
            System.out.println("DNI: " + llamada.getApellidos());
            System.out.println("DNI: " + llamada.getCp());

        } else {
            System.out.println("No existe ningun cliente con ese DNI.");
        }
        // Cierre de recursos
        em.close();
        emf.close();
    }

    private static void ModificarClienteExistente(String DNI) {
        // TODO: Implementar apartado C
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        // find busca por clave primaria; devuelve null si no existe
        Cliente llamada = em.find(Cliente.class, DNI);

        if (llamada != null) {
            // TODO: cambia el importe con su método set
            llamada.setCp("30520");

            System.out.println("Actualizada: " + llamada);
        } else {
            System.out.println("No existe ninguna llamada con ese código.");
        }
        em.getTransaction().commit();
    }

    private static void EliminarClienteExistente() {
        // TODO: Implementar apartado D
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        // find busca por clave primaria; devuelve null si no existe
        Cliente llamada = em.find(Cliente.class, "96878083K");

        if (llamada != null) {
            // TODO: cambia el importe con su método set
            TypedQuery<Cliente> eliminarCliente = em.createQuery("DELETE * FROM Cliente WHERE DNI='96878083K'", Cliente.class);
            System.out.println("Actualizada: " + llamada);
        } else {
            System.out.println("No existe ninguna llamada con ese código.");
        }
        em.getTransaction().commit();
    }


    private static void ConsultarClientesPorCP() {
        // TODO: Implementar apartado E
        EntityManager em = emf.createEntityManager();
        List<Cliente> lista = em.createQuery(
                "SELECT l FROM Cliente l", Cliente.class).getResultList();

        for (Cliente != null) {
            System.out.println("DNI: " + llamada.getDni());
            System.out.println("DNI: " + llamada.getApellidos());
            System.out.println("DNI: " + llamada.getCp() "\n");
        }

        // Cierre de recursos
        em.close();
        emf.close();
    }
}
