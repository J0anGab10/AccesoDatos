package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Juan Gabriel Galarza Claros
 */

@Entity
public class Pedido {
    @Id
    private String codigo;
    private Long idCliente;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Producto> productos = new ArrayList<>();

    public Pedido() {}
    public Pedido(String codigo, Long idCliente) {
        this.codigo = codigo;
        this.idCliente = idCliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public void añadirProducto(Producto producto) {
        productos.add(producto);

    }

    @Override
    public String toString() {
        return "pedido: " + codigo + "\nid Cliente: " + idCliente + "\nProductos: " + productos;
    }
}
