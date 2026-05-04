package com.example.tareaapi_luisfierro_biblioteca;

public class libros {
    private int libro_id;
    private String titulo;
    private String autor;
    private int categoria_id;
    private String nombre_categoria; // Adicional para mostrar el nombre en listas

    public libros() {}

    public libros(String titulo, String autor, int categoria_id) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria_id = categoria_id;
    }

    public int getLibro_id() {
        return libro_id;
    }

    public void setLibro_id(int libro_id) {
        this.libro_id = libro_id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getCategoria_id() {
        return categoria_id;
    }

    public void setCategoria_id(int categoria_id) {
        this.categoria_id = categoria_id;
    }

    public String getNombre_categoria() {
        return nombre_categoria;
    }

    public void setNombre_categoria(String nombre_categoria) {
        this.nombre_categoria = nombre_categoria;
    }

    @Override
    public String toString() {
        return titulo;
    }
}
