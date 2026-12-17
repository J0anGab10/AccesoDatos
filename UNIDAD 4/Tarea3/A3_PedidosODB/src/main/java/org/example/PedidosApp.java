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
        Scanner sc = new Scanner(System.in);
        EntityManagerFactory emf = null;
        EntityManager em = null;

        List<Producto> catalogo = new ArrayList<>();
        catalogo.add(new Producto("Teclado Mecanico", 20, 59.99));
        catalogo.add(new Producto("Raton Gaming", 20, 49.99));
        catalogo.add(new Producto("Ordenador Sobremesa", 5, 1499.99));
        catalogo.add(new Producto("Auriculares Inalambricos", 15, 89.99));

        try {
            System.out.print("Introduce el codigo del pedido: ");
            String codigo = sc.nextLine().trim();

            System.out.print("Introduce el ID del cliente: ");
            Long idCliente = Long.parseLong(sc.nextLine().trim());

            Pedido pedido = new Pedido(codigo, idCliente);

            System.out.println("\nCatalogo disponible:");
            for (int i = 0; i < catalogo.size(); i++) {
                Producto p = catalogo.get(i);
                System.out.printf("%d. %s - %.2f EUR (Stock: %d)%n", i + 1, p.getNombre(), p.getPrecio(), p.getStock());
            }

            int anadidos = 0;
            while (true) {
                System.out.print(anadidos < 2
                        ? "Elige el numero de producto a anadir (minimo 2): "
                        : "Elige otro producto (1-" + catalogo.size() + ") o 0 para terminar: ");
                int opcion = Integer.parseInt(sc.nextLine().trim());

                if (opcion == 0) {
                    if (anadidos >= 2) {
                        break;
                    }
                    System.out.println("Debes anadir al menos 2 productos al pedido.");
                    continue;
                }

                if (opcion < 1 || opcion > catalogo.size()) {
                    System.out.println("Opcion no valida.");
                    continue;
                }

                Producto seleccionado = catalogo.get(opcion - 1);
                pedido.añadirProducto(seleccionado);
                anadidos++;
                System.out.println("Anadido: " + seleccionado.getNombre());
            }

            emf = Persistence.createEntityManagerFactory("db/pedidos.odb");
            em = emf.createEntityManager();

            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.persist(pedido);
            tx.commit();

            System.out.println("\nPedido guardado correctamente:\n" + pedido);
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error al guardar el pedido: " + e.getMessage());
        } finally {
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