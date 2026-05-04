package com.example.tareaapi_luisfierro_biblioteca;

import com.google.gson.annotations.SerializedName;

public class prestamos {
    @SerializedName("prestamo_id")
    private int prestamo_id;
    @SerializedName("libro_id")
    private int libro_id;
    @SerializedName("usuario_cedula")
    private String usuario_cedula;
    @SerializedName("fecha_salida")
    private String fecha_salida;
    @SerializedName("fecha_devolucion_prevista")
    private String fecha_devolucion_prevista;
    @SerializedName("estado")
    private String estado;
    
    // Campos adicionales que devuelve la API en el GET de préstamos
    @SerializedName("titulo")
    private String titulo;
    @SerializedName("nombre_usuario")
    private String nombre_usuario;

    public prestamos() {}

    public prestamos(int libro_id, String usuario_cedula, String fecha_devolucion_prevista) {
        this.libro_id = libro_id;
        this.usuario_cedula = usuario_cedula;
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
    }

    public int getPrestamo_id() {
        return prestamo_id;
    }

    public void setPrestamo_id(int prestamo_id) {
        this.prestamo_id = prestamo_id;
    }

    public int getLibro_id() {
        return libro_id;
    }

    public void setLibro_id(int libro_id) {
        this.libro_id = libro_id;
    }

    public String getUsuario_cedula() {
        return usuario_cedula;
    }

    public void setUsuario_cedula(String usuario_cedula) {
        this.usuario_cedula = usuario_cedula;
    }

    public String getFecha_salida() {
        return fecha_salida;
    }

    public void setFecha_salida(String fecha_salida) {
        this.fecha_salida = fecha_salida;
    }

    public String getFecha_devolucion_prevista() {
        return fecha_devolucion_prevista;
    }

    public void setFecha_devolucion_prevista(String fecha_devolucion_prevista) {
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getNombre_usuario() {
        return nombre_usuario;
    }

    public void setNombre_usuario(String nombre_usuario) {
        this.nombre_usuario = nombre_usuario;
    }
}
