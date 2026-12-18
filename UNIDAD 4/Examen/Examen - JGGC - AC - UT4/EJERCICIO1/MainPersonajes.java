package org.example;

import jakarta.persistence.*;

import java.util.List;

public class MainPersonajes {
    public static void main(String[] args) {
        // Ruta del fichero .odb donde se guardarán los objetos
        String rutaBd = "db/personajesJuego.odb";

        // Abrir conexión
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(rutaBd);
        EntityManager em = emf.createEntityManager();

        // Obtenemos el objeto de transacción para agrupar los cambios
        EntityTransaction tx = em.getTransaction();

        try {
            // Iniciar transacción
            tx.begin();

            // Crear y persistir al menos 5 personajes
            Personaje p1 = new Personaje("Arthas", "Guerrero", 10);
            Personaje p2 = new Personaje("Jaina", "Mago", 12);
            Personaje p3 = new Personaje("Sylvanas", "Arquero", 8);
            Personaje p4 = new Personaje("Thrall", "Chamán", 14);
            Personaje p5 = new Personaje("Anduin", "Sacerdote", 9);

            // guardamos en la base de datos
            em.persist(p1);
            em.persist(p2);
            em.persist(p3);
            em.persist(p4);
            em.persist(p5);

            // Confirmar transacción
            tx.commit();
            System.out.println("Productos guardados correctamente en " + rutaBd);

            // Consultar productos con stock menor que 20 mediante JPQL
            String buscaNombre = "Thrall";
            TypedQuery<Personaje> query = em.createQuery("SELECT p FROM Personaje p WHERE p.nombre = :limite", Personaje.class);

            query.setParameter("limite", buscaNombre);
            List<Personaje> nombreEncontrado = query.getResultList();

            System.out.println("=== Personaje con nombre = " + buscaNombre + " ===");
            for (Personaje p : nombreEncontrado) {
                System.out.println(p);
            }

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al guardar los productos: " + e.getMessage());
        } finally {
            // Cerrar conexiones
            if (em.isOpen()) {
                em.close();
            }
            if (emf.isOpen()) {
                emf.close();
            }
            System.out.println("Conexión cerrada.");
        }
    }
}
