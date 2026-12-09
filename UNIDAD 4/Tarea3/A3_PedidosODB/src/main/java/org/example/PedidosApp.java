package org.example;

import jakarta.persistence.*;
import java.util.*;

import static com.objectdb.o.MSS.bd;

/**
 * @author Juan Gabriel Galarza Claros
 */

public class PedidosApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory(bd/pedidos.odb);
            em = emf.createEntityManager();

            List<Producto> catalogo = new ArrayList<>();
            catalogo.add(new Producto("Teclado Mecanico", 20,59.99));
            catalogo.add(new Producto("Raton", 20,59.99));
            catalogo.add(new Producto("Ordenador Sobremesa", 2,2.000));

            em.getTransaction().begin();
        }catch () {

        }

    }
}
