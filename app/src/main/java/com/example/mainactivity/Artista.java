package com.example.mainactivity;

public class Artista {
    private String nroid;
    private String nombre;
    private String nacionalidad;
    private String genero;

    public Artista(String nroid, String nombre, String nacionalidad, String genero) {
        this.nroid = nroid;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.genero = genero;
    }

    public String getNroid() {
        return nroid;
    }

    public void setNroid(String codigo) {
        this.nroid = nroid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}