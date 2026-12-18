package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MainMisiones {
    public static void main(String[] args) {
        String rutaBd = "db/participantes.odb";

        // 1. Abrir conexión: emf gestiona la BD y em ejecuta las operaciones con objetos
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(rutaBd);
        EntityManager em = emf.createEntityManager();

        // Obtenemos el objeto de transacción para agrupar los cambios
        EntityTransaction tx = em.getTransaction();

        try {
            // 2. Iniciar transacción
            tx.begin();

            List<Personaje> participantes1 = new ArrayList<>();
            List<Personaje> participantes2 = new ArrayList<>();

            Personaje p1 = (new Personaje("Ana", "Tropa", 10));
            Personaje p2 = (new Personaje("Jorge", "Tropa", 5));
            Personaje p3 = (new Personaje("Lucía", "Escudero", 15));
            Personaje p4 = (new Personaje("Luis", "Escudero", 5));

            participantes1.add(p1);
            participantes1.add(p2);
            participantes2.add(p3);
            participantes2.add(p4);

            Mision m1 = new Mision("Rescatar al rey", participantes1);
            Mision m2 = new Mision("Derrotar al dragon", participantes2);

            // em.persist() marca cada objeto para guardarlo en la base de datos
            em.persist(m1);
            em.persist(m2);

            // 4. Confirmar transacción: aquí se graban de verdad los cambios en el .odb
            tx.commit();
            System.out.println("Datos guardados correctamente en " + rutaBd);

            // Consultar obtenga los personajes de la misión "Rescatar al rey" mediante JPQL
            String buscaDescripcion = "Rescatar al rey";
            TypedQuery<Personaje> query = em.createQuery("SELECT p FROM Mision p WHERE p.participantes = :limite", Personaje.class);

            query.setParameter("limite", buscaDescripcion);
            List<Personaje> nombreEncontrado = query.getResultList();

            System.out.println("=== Mision con descripción = " + buscaDescripcion + " ===");
            for (Personaje p : nombreEncontrado) {
                System.out.println(p);
            }

        }catch (Exception e) {
            // Si algo falla antes del commit, deshacemos la transacción si sigue activa
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al guardar los productos: " + e.getMessage());
        } finally {
            // 5. Cerrar conexiones: primero EntityManager y luego EntityManagerFactory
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