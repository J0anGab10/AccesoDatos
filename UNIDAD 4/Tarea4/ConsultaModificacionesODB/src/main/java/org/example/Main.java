package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
            TypedQuery<Producto> query = em.createQuery(
                    "SELECT p FROM Producto p WHERE p.stock < :limite",
                    Producto.class
            );
            query.setParameter("limite", limiteStock);
            List<Producto> bajoStock = query.getResultList();

            System.out.println("=== PRODUCTOS CON STOCK < " + limiteStock + " ===");
            for (Producto p : bajoStock) {
                System.out.println(p);
        }try {

        }
    }
}