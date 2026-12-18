package org.example;

import jakarta.persistence.*;

public class InventarioApp {

    public static void main(String[] args) {
        // Ruta del fichero .odb donde se guardarán los objetos
        String rutaBd = "db/inventario.odb";

        // 1. Abrir conexión: emf gestiona la BD y em ejecuta las operaciones con objetos
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(rutaBd);
        EntityManager em = emf.createEntityManager();

        // Obtenemos el objeto de transacción para agrupar los cambios
        EntityTransaction tx = em.getTransaction();

        try {
            // 2. Iniciar transacción
            tx.begin();

            // 3. Crear y persistir al menos 5 productos de tecnología/videojuegos
            Producto p1 = new Producto("PlayStation 5 Slim", 12,449.99);
            Producto p2 = new Producto("Nintendo Switch OLED", 18, 319.95);
            Producto p3 = new Producto("The Legend of Zelda: Tears of the Kingdom", 25, 59.99);
            Producto p4 = new Producto("Teclado Mecánico RGB", 15, 89.50);
            Producto p5 = new Producto("Monitor Gaming 27\" 144Hz", 8, 199.00);

            // em.persist() marca cada objeto para guardarlo en la base de datos
            em.persist(p1);
            em.persist(p2);
            em.persist(p3);
            em.persist(p4);
            em.persist(p5);

            // 4. Confirmar transacción: aquí se graban de verdad los cambios en el .odb
            tx.commit();
            System.out.println("Productos guardados correctamente en " + rutaBd);

        } catch (Exception e) {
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
