package com.example.Curso.model;

public class Curso {

    private Long id;
    private String nombre;
    private int duracionSemanas;
    private String profesor;

    public Curso() {}

    public Curso(Long id, String nombre, int duracionSemanas, String profesor) {
        this.id = id;
        this.nombre = nombre;
        this.duracionSemanas = duracionSemanas;
        this.profesor = profesor;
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

    public int getDuracionSemanas() {
        return duracionSemanas;
    }

    public void setDuracionSemanas(int duracionSemanas) {
        this.duracionSemanas = duracionSemanas;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }
}
