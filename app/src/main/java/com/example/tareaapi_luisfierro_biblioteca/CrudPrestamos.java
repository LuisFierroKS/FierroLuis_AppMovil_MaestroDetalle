package com.example.tareaapi_luisfierro_biblioteca;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CrudPrestamos extends AppCompatActivity {

    public EditText txtPrestamoId, txtUsuarioCedula, txtFechaPrevista;
    public LinearLayout containerLibros;
    private ApiClient apiClient;
    private Gson gson;
    private List<CheckBox> checkBoxesLibros = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crud_prestamos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_prestamos), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtPrestamoId = findViewById(R.id.txtPrestamoId);
        txtUsuarioCedula = findViewById(R.id.txtUsuarioCedula);
        txtFechaPrevista = findViewById(R.id.txtFechaPrevista);
        containerLibros = findViewById(R.id.containerLibros);

        apiClient = new ApiClient();
        gson = new Gson();

        txtFechaPrevista.setOnClickListener(v -> showDatePicker());
        cargarLibros();
    }

    public void cmdCrearMultiple_onClick(View v) {
        String cedula = txtUsuarioCedula.getText().toString();
        String fecha = txtFechaPrevista.getText().toString();
        
        List<Integer> librosIds = new ArrayList<>();
        for (CheckBox cb : checkBoxesLibros) {
            if (cb.isChecked()) {
                librosIds.add((Integer) cb.getTag());
            }
        }

        if (cedula.isEmpty() || fecha.isEmpty() || librosIds.isEmpty()) {
            Toast.makeText(this, "Cédula, fecha y al menos un libro son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("usuario_cedula", cedula);
        requestBody.put("fecha_devolucion_prevista", fecha);
        requestBody.put("libros_ids", librosIds);

        apiClient.createMultiplePrestamos(requestBody, new SimpleCallback("Préstamos registrados con éxito"));
    }

    public void cmdLeer_onClick(View v) {
        String idStr = txtPrestamoId.getText().toString();
        if (idStr.isEmpty()) {
            Toast.makeText(this, "Ingrese ID", Toast.LENGTH_SHORT).show();
            return;
        }
        apiClient.getPrestamo(Integer.parseInt(idStr), new Callback() {
            @Override
            public void onFailure(Call call, IOException e) { showToast("Error de conexión"); }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String responseData = response.body().string();
                if (response.isSuccessful()) {
                    runOnUiThread(() -> {
                        try {
                            prestamos p;
                            if (responseData.trim().startsWith("[")) {
                                Type listType = new TypeToken<ArrayList<prestamos>>(){}.getType();
                                List<prestamos> list = gson.fromJson(responseData, listType);
                                p = list.isEmpty() ? null : list.get(0);
                            } else {
                                p = gson.fromJson(responseData, prestamos.class);
                            }

                            if (p != null) {
                                txtUsuarioCedula.setText(p.getUsuario_cedula());
                                txtFechaPrevista.setText(p.getFecha_devolucion_prevista());

                                for (CheckBox cb : checkBoxesLibros) cb.setChecked(false);
                                for (CheckBox cb : checkBoxesLibros) {
                                    if (cb.getTag().equals(p.getLibro_id())) {
                                        cb.setChecked(true);
                                        break;
                                    }
                                }
                                showToast("Leído: " + (p.getTitulo() != null ? p.getTitulo() : "Éxito"));
                            }
                        } catch (Exception e) {
                            showToast("Error al procesar JSON");
                        }
                    });
                } else {
                    showToast("No encontrado (" + response.code() + ")");
                }
            }
        });
    }

    public void cmdBorrar_onClick(View v) {
        String idStr = txtPrestamoId.getText().toString();
        if (idStr.isEmpty()) return;
        apiClient.deletePrestamo(Integer.parseInt(idStr), new SimpleCallback("Préstamo eliminado"));
    }

    public void cmdActualizar_onClick(View v) {
        String idStr = txtPrestamoId.getText().toString();
        String cedula = txtUsuarioCedula.getText().toString();
        String fecha = txtFechaPrevista.getText().toString();

        if (idStr.isEmpty() || cedula.isEmpty() || fecha.isEmpty()) {
            Toast.makeText(this, "ID, Cédula y Fecha son obligatorios para actualizar", Toast.LENGTH_SHORT).show();
            return;
        }

        // Buscamos el primer libro seleccionado para la actualización individual
        int libroId = -1;
        for (CheckBox cb : checkBoxesLibros) {
            if (cb.isChecked()) {
                libroId = (Integer) cb.getTag();
                break;
            }
        }

        if (libroId == -1) {
            Toast.makeText(this, "Seleccione al menos un libro", Toast.LENGTH_SHORT).show();
            return;
        }

        prestamos p = new prestamos();
        p.setUsuario_cedula(cedula);
        p.setFecha_devolucion_prevista(fecha);
        p.setLibro_id(libroId);
        p.setEstado("Activo");

        apiClient.updatePrestamo(Integer.parseInt(idStr), p, new SimpleCallback("Préstamo actualizado exitosamente"));
    }

    private void cargarLibros() {
        apiClient.getLibros(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) { showToast("Error al cargar libros"); }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    Type listType = new TypeToken<ArrayList<libros>>(){}.getType();
                    List<libros> listaLibros = gson.fromJson(response.body().string(), listType);
                    runOnUiThread(() -> {
                        containerLibros.removeAllViews();
                        checkBoxesLibros.clear();
                        for (libros libro : listaLibros) {
                            CheckBox cb = new CheckBox(CrudPrestamos.this);
                            cb.setText(libro.getTitulo() + " (" + libro.getAutor() + ")");
                            cb.setTag(libro.getLibro_id());
                            containerLibros.addView(cb);
                            checkBoxesLibros.add(cb);
                        }
                    });
                }
            }
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String selectedDate = year + "-" + String.format("%02d", (month + 1)) + "-" + String.format("%02d", dayOfMonth);
            txtFechaPrevista.setText(selectedDate);
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showToast(String message) {
        runOnUiThread(() -> Toast.makeText(CrudPrestamos.this, message, Toast.LENGTH_SHORT).show());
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
                    txtUsuarioCedula.setText("");
                    txtFechaPrevista.setText("");
                    for (CheckBox cb : checkBoxesLibros) cb.setChecked(false);
                });
            } else {
                showToast("Error servidor: " + response.code());
            }
        }
    }
}
