package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * @author Juan Gabriel Galarza Claros
 */

public class PedidosApp {
    public static void main(String[] args) {
        // Scanner para leer lo que el usuario escriba por consola
        Scanner sc = new Scanner(System.in);

        // Objetos de conexión a ObjectDB (se inicializan en null para poder cerrarlos en el finally)
        EntityManagerFactory emf = null;
        EntityManager em = null;

        // Catálogo de ejemplo con productos disponibles para añadir al pedido
        List<Producto> catalogo = new ArrayList<>();
        catalogo.add(new Producto("Teclado Mecanico", 20, 59.99));
        catalogo.add(new Producto("Raton Gaming", 20, 49.99));
        catalogo.add(new Producto("Ordenador Sobremesa", 5, 1499.99));
        catalogo.add(new Producto("Auriculares Inalambricos", 15, 89.99));

        try {
            // Pedimos los datos principales del pedido al usuario
            System.out.print("Introduce el codigo del pedido: ");
            String codigo = sc.nextLine().trim();

            System.out.print("Introduce el ID del cliente: ");
            Long idCliente = Long.parseLong(sc.nextLine().trim());

            // Creamos el objeto Pedido (su lista de productos empieza vacía)
            Pedido pedido = new Pedido(codigo, idCliente);

            // Mostramos por pantalla el catálogo numerado del 1 en adelante
            System.out.println("\nCatalogo disponible:");
            for (int i = 0; i < catalogo.size(); i++) {
                Producto p = catalogo.get(i);
                System.out.printf("%d. %s - %.2f EUR (Stock: %d)%n", i + 1, p.getNombre(), p.getPrecio(), p.getStock());
            }

            // Contador de productos añadidos: el enunciado pide al menos 2
            int anadidos = 0;
            while (true) {
                // Cambiamos el texto del mensaje según si ya lleva al menos 2 productos o no
                System.out.print(anadidos < 2
                        ? "Elige el numero de producto a anadir (minimo 2): "
                        : "Elige otro producto (1-" + catalogo.size() + ") o 0 para terminar: ");
                int opcion = Integer.parseInt(sc.nextLine().trim());

                // Si el usuario elige 0, solo salimos del bucle si ya añadió al menos 2 productos
                if (opcion == 0) {
                    if (anadidos >= 2) {
                        break;
                    }
                    System.out.println("Debes anadir al menos 2 productos al pedido.");
                    continue;
                }

                // Validamos que el número esté dentro del rango del catálogo
                if (opcion < 1 || opcion > catalogo.size()) {
                    System.out.println("Opcion no valida.");
                    continue;
                }

                // Recuperamos el producto elegido (restamos 1 porque la lista empieza en 0)
                Producto seleccionado = catalogo.get(opcion - 1);
                pedido.añadirProducto(seleccionado);
                anadidos++;
                System.out.println("Anadido: " + seleccionado.getNombre());
            }

            // Abrimos la conexión con el archivo de base de datos ObjectDB
            emf = Persistence.createEntityManagerFactory("db/pedidos.odb");
            em = emf.createEntityManager();

            // Iniciamos transacción, guardamos solo 'pedido' (los productos van en cascada) y confirmamos
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.persist(pedido);
            tx.commit();

            System.out.println("\nPedido guardado correctamente:\n" + pedido);
        } catch (Exception e) {
            // Si ocurre cualquier error y hay una transacción abierta, deshacemos los cambios
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error al guardar el pedido: " + e.getMessage());
        } finally {
            // Cerramos recursos pase lo que pase: primero EntityManager, luego EntityManagerFactory y Scanner
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
            sc.close();
        }
    }
}