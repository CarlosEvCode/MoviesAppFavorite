package com.example.moviesappfavorite.entidades;

public class Pelicula {
    private int idpelicula;
    private String titulo;
    private int duracionMin;
    private int lanzamiento;
    private String sinopsis;
    private String genero;

    //agregar
    public Pelicula(String titulo, String sinopsis, String genero, int duracionMin, int lanzamiento) {
        this.genero = genero;
        this.sinopsis = sinopsis;
        this.lanzamiento = lanzamiento;
        this.duracionMin = duracionMin;
        this.titulo = titulo;
    }

    //update
    public Pelicula(int idpelicula, String titulo, int duracionMin, int lanzamiento, String sinopsis, String genero) {
        this.idpelicula = idpelicula;
        this.titulo = titulo;
        this.duracionMin = duracionMin;
        this.lanzamiento = lanzamiento;
        this.sinopsis = sinopsis;
        this.genero = genero;
    }

    public Pelicula() {
    }

    public int getIdpelicula() {
        return idpelicula;
    }

    public void setIdpelicula(int idpelicula) {
        this.idpelicula = idpelicula;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    public int getLanzamiento() {
        return lanzamiento;
    }

    public void setLanzamiento(int lanzamiento) {
        this.lanzamiento = lanzamiento;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
