package org.example;

import jakarta.persistence.*;

public class InventarioApp {

    public static void main(String[] args) {
// Abrir la conexión (si la base de datos no existe, se crea)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("db/InventarioApp.odb");
        EntityManager em = emf.createEntityManager();
// ... operaciones con la base de datos ...

        em.getTransaction().begin();
        // Guardamos 5 productos en nuestra base de dat
        Producto p1 = new Producto("Ordenador Gaming", 1600.99, 10);
        Producto p2 = new Producto("Portatil Gaming", 1100.99, 10);
        Producto p3 = new Producto("Ordenador Oficina", 1000.99, 10);
        Producto p4 = new Producto("Portatil Oficina", 750.99, 10);
        Producto p5 = new Producto("Portatil Mini", 500.99, 10);

        em.persist(p1);
        em.persist(p2);
        em.persist(p3);
        em.persist(p4);
        em.persist(p5);

        em.getTransaction().commit();

// Cerrar la conexión: primero el EntityManager, después la factoría
        em.close();
        emf.close();
    }
}
