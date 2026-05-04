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

public class CrudUsuarios extends AppCompatActivity {

    public EditText txtCedula, txtNombre, txtApellido, txtCorreo;
    private ApiClient apiClient;
    private Gson gson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crud_usuarios);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_usuarios), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtCedula = findViewById(R.id.txtCedula);
        txtNombre = findViewById(R.id.txtNombre);
        txtApellido = findViewById(R.id.txtApellido);
        txtCorreo = findViewById(R.id.txtCorreo);

        apiClient = new ApiClient();
        gson = new Gson();
    }

    public void cmdCrear_onClick(View v) {
        Usuarios user = getInputs();
        if (user == null) return;
        apiClient.createUsuario(user, new SimpleCallback("Usuario creado"));
    }

    public void cmdLeer_onClick(View v) {
        String cedula = txtCedula.getText().toString();
        if (cedula.isEmpty()) {
            Toast.makeText(this, "Ingrese cédula", Toast.LENGTH_SHORT).show();
            return;
        }
        apiClient.getUsuario(cedula, new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                showToast("Error de conexión");
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    Usuarios user = gson.fromJson(response.body().string(), Usuarios.class);
                    runOnUiThread(() -> {
                        txtNombre.setText(user.getNombre());
                        txtApellido.setText(user.getApellido());
                        txtCorreo.setText(user.getCorreo());
                        Toast.makeText(CrudUsuarios.this, "Leído", Toast.LENGTH_SHORT).show();
                    });
                } else {
                    showToast("Usuario no encontrado");
                }
            }
        });
    }

    public void cmdActualizar_onClick(View v) {
        Usuarios user = getInputs();
        if (user == null) return;
        apiClient.updateUsuario(user.getCedula(), user, new SimpleCallback("Usuario actualizado"));
    }

    public void cmdBorrar_onClick(View v) {
        String cedula = txtCedula.getText().toString();
        if (cedula.isEmpty()) {
            Toast.makeText(this, "Ingrese cédula", Toast.LENGTH_SHORT).show();
            return;
        }
        apiClient.deleteUsuario(cedula, new SimpleCallback("Usuario eliminado"));
    }

    private Usuarios getInputs() {
        String cedula = txtCedula.getText().toString();
        String nombre = txtNombre.getText().toString();
        String apellido = txtApellido.getText().toString();
        String correo = txtCorreo.getText().toString();

        if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || correo.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return null;
        }
        return new Usuarios(cedula, nombre, apellido, correo);
    }

    private void showToast(String message) {
        runOnUiThread(() -> Toast.makeText(CrudUsuarios.this, message, Toast.LENGTH_SHORT).show());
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
                    txtCedula.setText("");
                    txtNombre.setText("");
                    txtApellido.setText("");
                    txtCorreo.setText("");
                });
            } else {
                showToast("Error servidor: " + response.code());
            }
        }
    }
}
