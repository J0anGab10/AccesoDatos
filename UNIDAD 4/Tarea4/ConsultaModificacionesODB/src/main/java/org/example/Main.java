package org.example;

import jakarta.persistence.*;

import java.util.List;

/**
 * @author Juan Gabriel Galarza Claros
 */
public class Main {
    public static void main(String[] args) {
        // Establecemos conexion con la base de datos
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("db/InventarioCompleto.odb");
        EntityManager em = emf.createEntityManager();

        try {
            // a) Consultar productos con stock menor que 20 mediante JPQL
            int limiteStock = 20;
            TypedQuery<Producto> query = em.createQuery("SELECT p FROM Producto p WHERE p.stock < :limite",
                    Producto.class);

            query.setParameter("limite", limiteStock);
            List<Producto> bajoStock = query.getResultList();

            System.out.println("=== PRODUCTOS CON STOCK < " + limiteStock + " ===");
            for (Producto p : bajoStock) {
                System.out.println(p);
            }

            // b) y c) Modificar precio (id 5 -> 140) y stock (id 17 -> -3) en una transaccion
            em.getTransaction().begin();

            Producto prodPrecio = em.find(Producto.class, 5L);
            if (prodPrecio != null) {
                System.out.println("\nAntes id 5 precio: " + prodPrecio.getPrecio());
                prodPrecio.setPrecio(140.0);
                System.out.println("Despues id 5 precio: " + prodPrecio.getPrecio());
            }

            Producto prodStock = em.find(Producto.class, 17L);
            if (prodStock != null) {
                System.out.println("\nAntes id 17 stock: " + prodStock.getStock());
                prodStock.setStock(prodStock.getStock() - 3);
                System.out.println("Despues id 17 stock: " + prodStock.getStock());
            }

            em.getTransaction().commit();
            System.out.println("\nCambios guardados.");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
            System.out.println("Conexion cerrada.");
        }
    }
}