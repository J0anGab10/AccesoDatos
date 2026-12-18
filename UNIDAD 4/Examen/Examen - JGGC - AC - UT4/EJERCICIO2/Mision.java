package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Mision {
    @Id
    @GeneratedValue
    private Long id;
    private String descripcion;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Personaje> participantes = new ArrayList<>();

    public Mision() {}

    public Mision(String descripcion, List<Personaje> participantes) {
        this.descripcion = descripcion;
        this.participantes = participantes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Personaje> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(List<Personaje> participantes) {
        this.participantes = participantes;
    }

    public void añadirPersonaje(Personaje personaje) {
        participantes.add(personaje);
    }

    @Override
    public String toString() {
        return "Descripción: " + descripcion + "\nPersonajes: " + participantes;
    }
}
