package com.example.tareaapi_luisfierro_biblioteca;

public class Categorias {
    private int categoria_id;
    private String nombre_categoria;

    public Categorias() {}

    public Categorias(String nombre_categoria) {
        this.nombre_categoria = nombre_categoria;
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
        return nombre_categoria;
    }
}
