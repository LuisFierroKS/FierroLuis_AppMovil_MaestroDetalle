package com.example.tareaapi_luisfierro_biblioteca;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.gson.Gson;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import java.io.IOException;

public class CrudCategorias extends AppCompatActivity {

    public EditText txtCategoriaId, txtNombreCat;
    private ApiClient apiClient;
    private Gson gson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crud_categorias);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_categorias), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtCategoriaId = findViewById(R.id.txtCategoriaId);
        txtNombreCat = findViewById(R.id.txtNombreCat);

        apiClient = new ApiClient();
        gson = new Gson();
    }

    public void cmdCrear_onClick(View v) {
        String nombre = txtNombreCat.getText().toString();
        if (nombre.isEmpty()) {
            Toast.makeText(this, "Ingrese el nombre", Toast.LENGTH_SHORT).show();
            return;
        }
        Categorias cat = new Categorias(nombre);
        apiClient.createCategoria(cat, new SimpleCallback("Creado con éxito"));
    }

    public void cmdLeer_onClick(View v) {
        String idStr = txtCategoriaId.getText().toString();
        if (idStr.isEmpty()) {
            Toast.makeText(this, "Ingrese ID para leer", Toast.LENGTH_SHORT).show();
            return;
        }
        apiClient.getCategoria(Integer.parseInt(idStr), new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                showToast("Error al leer");
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    Categorias cat = gson.fromJson(response.body().string(), Categorias.class);
                    runOnUiThread(() -> {
                        txtNombreCat.setText(cat.getNombre_categoria());
                        Toast.makeText(CrudCategorias.this, "Leído", Toast.LENGTH_SHORT).show();
                    });
                } else {
                    showToast("No encontrado");
                }
            }
        });
    }

    public void cmdActualizar_onClick(View v) {
        String idStr = txtCategoriaId.getText().toString();
        String nombre = txtNombreCat.getText().toString();
        if (idStr.isEmpty() || nombre.isEmpty()) {
            Toast.makeText(this, "Ingrese ID y nombre", Toast.LENGTH_SHORT).show();
            return;
        }
        Categorias cat = new Categorias(nombre);
        apiClient.updateCategoria(Integer.parseInt(idStr), cat, new SimpleCallback("Actualizado con éxito"));
    }

    public void cmdBorrar_onClick(View v) {
        String idStr = txtCategoriaId.getText().toString();
        if (idStr.isEmpty()) {
            Toast.makeText(this, "Ingrese ID para borrar", Toast.LENGTH_SHORT).show();
            return;
        }
        apiClient.deleteCategoria(Integer.parseInt(idStr), new SimpleCallback("Eliminado con éxito"));
    }

    private void showToast(String message) {
        runOnUiThread(() -> Toast.makeText(CrudCategorias.this, message, Toast.LENGTH_SHORT).show());
    }

    private class SimpleCallback implements Callback {
        private String successMsg;

        public SimpleCallback(String successMsg) {
            this.successMsg = successMsg;
        }

        @Override
        public void onFailure(Call call, IOException e) {
            showToast("Error de conexión");
        }

        @Override
        public void onResponse(Call call, Response response) throws IOException {
            if (response.isSuccessful()) {
                showToast(successMsg);
                runOnUiThread(() -> {
                    txtCategoriaId.setText("");
                    txtNombreCat.setText("");
                });
            } else {
                showToast("Error: " + response.code());
            }
        }
    }
}
