package org.example;

import jakarta.persistence.*;

@Entity
public class Personaje {
    
    @Id
    @GeneratedValue
    private Long id;

    private String nombre;
    private String clasePersonaje;
    private int nivel;

    public Personaje() {}

    public Personaje(String nombre, String clasePersonaje, int nivel) {
        this.nombre = nombre;
        this.clasePersonaje = clasePersonaje;
        this.nivel = nivel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClasePersonaje() {
        return clasePersonaje;
    }

    public void setClasePersonaje(String clasePersonaje) {
        this.clasePersonaje = clasePersonaje;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nClase Personaje: " + clasePersonaje + "\nNivel: " + nivel;
    }
}
