package com.example.tareaapi_luisfierro_biblioteca;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CrudLibros extends AppCompatActivity {

    private EditText txtLibroId, txtTitulo, txtAutor, txtCatId;
    private Button btnCrear, btnLeer, btnActualizar, btnBorrar;
    private ApiClient apiClient;
    private Gson gson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crud_libros);

        txtLibroId = findViewById(R.id.txtLibroId);
        txtTitulo = findViewById(R.id.txtTitulo);
        txtAutor = findViewById(R.id.txtAutor);
        txtCatId = findViewById(R.id.txtCatId);
        btnCrear = findViewById(R.id.btnCrear);
        btnLeer = findViewById(R.id.btnLeer);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnBorrar = findViewById(R.id.btnBorrar);

        apiClient = new ApiClient();
        gson = new Gson();

        btnCrear.setOnClickListener(v -> {
            libros libro = getInputs();
            if (libro == null) return;
            apiClient.createLibro(libro, new SimpleCallback("Libro creado"));
        });

        btnLeer.setOnClickListener(v -> {
            String idStr = txtLibroId.getText().toString();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Ingrese ID", Toast.LENGTH_SHORT).show();
                return;
            }
            apiClient.getLibro(Integer.parseInt(idStr), new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    showToast("Error de conexión");
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    String responseData = response.body().string();
                    if (response.isSuccessful()) {
                        runOnUiThread(() -> {
                            try {
                                libros libro = null;
                                if (responseData.trim().startsWith("[")) {
                                    Type listType = new TypeToken<ArrayList<libros>>(){}.getType();
                                    List<libros> list = gson.fromJson(responseData, listType);
                                    if (list != null && !list.isEmpty()) {
                                        libro = list.get(0);
                                    }
                                } else {
                                    libro = gson.fromJson(responseData, libros.class);
                                }

                                if (libro != null && libro.getTitulo() != null) {
                                    txtTitulo.setText(libro.getTitulo());
                                    txtAutor.setText(libro.getAutor());
                                    txtCatId.setText(String.valueOf(libro.getCategoria_id()));
                                    Toast.makeText(CrudLibros.this, "Leído: " + libro.getTitulo(), Toast.LENGTH_SHORT).show();
                                } else {
                                    showToast("No se encontraron datos válidos");
                                }
                            } catch (Exception e) {
                                showToast("Error al procesar respuesta");
                            }
                        });
                    } else {
                        showToast("No encontrado (" + response.code() + ")");
                    }
                }
            });
        });

        btnActualizar.setOnClickListener(v -> {
            String idStr = txtLibroId.getText().toString();
            libros libro = getInputs();
            if (idStr.isEmpty() || libro == null) return;
            apiClient.updateLibro(Integer.parseInt(idStr), libro, new SimpleCallback("Libro actualizado"));
        });

        btnBorrar.setOnClickListener(v -> {
            String idStr = txtLibroId.getText().toString();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Ingrese ID", Toast.LENGTH_SHORT).show();
                return;
            }
            apiClient.deleteLibro(Integer.parseInt(idStr), new SimpleCallback("Libro eliminado"));
        });
    }

    private libros getInputs() {
        String titulo = txtTitulo.getText().toString();
        String autor = txtAutor.getText().toString();
        String catIdStr = txtCatId.getText().toString();

        if (titulo.isEmpty() || autor.isEmpty() || catIdStr.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return null;
        }
        return new libros(titulo, autor, Integer.parseInt(catIdStr));
    }

    private void showToast(String message) {
        runOnUiThread(() -> Toast.makeText(CrudLibros.this, message, Toast.LENGTH_SHORT).show());
    }

    private class SimpleCallback implements Callback {
        private String successMsg;
        public SimpleCallback(String msg) { this.successMsg = msg; }

        @Override
        public void onFailure(Call call, IOException e) { showToast("Error: " + e.getMessage()); }

        @Override
        public void onResponse(Call call, Response response) throws IOException {
            if (response.isSuccessful()) {
                showToast(successMsg);
                runOnUiThread(() -> {
                    txtLibroId.setText("");
                    txtTitulo.setText("");
                    txtAutor.setText("");
                    txtCatId.setText("");
                });
            } else {
                showToast("Error servidor: " + response.code());
            }
        }
    }
}
