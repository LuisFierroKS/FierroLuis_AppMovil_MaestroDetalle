package com.example.tareaapi_luisfierro_biblioteca;

import com.google.gson.Gson;
import okhttp3.*;

import java.io.IOException;

public class ApiClient {
    private static final String BASE_URL = "https://biblioteca-api-j1oa.onrender.com/api";
    private final OkHttpClient client;
    private final Gson gson;

    public ApiClient() {
        this.client = new OkHttpClient();
        this.gson = new Gson();
    }

    // --- CATEGORIAS ---

    public void getCategorias(Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/categorias")
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void getCategoria(int id, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/categorias/" + id)
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void createCategoria(Categorias categoria, Callback callback) {
        String json = gson.toJson(categoria);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/categorias")
                .post(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void updateCategoria(int id, Categorias categoria, Callback callback) {
        String json = gson.toJson(categoria);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/categorias/" + id)
                .put(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void deleteCategoria(int id, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/categorias/" + id)
                .delete()
                .build();
        client.newCall(request).enqueue(callback);
    }

    // --- USUARIOS ---

    public void getUsuarios(Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/usuarios")
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void getUsuario(String cedula, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/usuarios/" + cedula)
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void createUsuario(Usuarios usuario, Callback callback) {
        String json = gson.toJson(usuario);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/usuarios")
                .post(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void updateUsuario(String cedula, Usuarios usuario, Callback callback) {
        String json = gson.toJson(usuario);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/usuarios/" + cedula)
                .put(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void deleteUsuario(String cedula, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/usuarios/" + cedula)
                .delete()
                .build();
        client.newCall(request).enqueue(callback);
    }

    // --- LIBROS ---

    public void getLibros(Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/libros")
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void getLibro(int id, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/libros/" + id)
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void createLibro(libros libro, Callback callback) {
        String json = gson.toJson(libro);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/libros")
                .post(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void updateLibro(int id, libros libro, Callback callback) {
        String json = gson.toJson(libro);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/libros/" + id)
                .put(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void deleteLibro(int id, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/libros/" + id)
                .delete()
                .build();
        client.newCall(request).enqueue(callback);
    }

    // --- PRESTAMOS ---

    public void getPrestamos(Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/prestamos")
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void getPrestamo(int id, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/prestamos/" + id)
                .get()
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void createPrestamo(prestamos prestamo, Callback callback) {
        String json = gson.toJson(prestamo);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/prestamos")
                .post(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void updatePrestamo(int id, prestamos prestamo, Callback callback) {
        String json = gson.toJson(prestamo);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/prestamos/" + id)
                .put(body)
                .build();
        client.newCall(request).enqueue(callback);
    }

    public void deletePrestamo(int id, Callback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/prestamos/" + id)
                .delete()
                .build();
        client.newCall(request).enqueue(callback);
    }

    // --- PRESTAMOS MULTIPLES (BATCH) ---

    public void createMultiplePrestamos(Object bodyData, Callback callback) {
        String json = gson.toJson(bodyData);
        RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/prestamos/multiples")
                .post(body)
                .build();
        client.newCall(request).enqueue(callback);
    }
}
