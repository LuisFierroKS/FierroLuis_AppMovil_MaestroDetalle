package com.example.tareaapi_luisfierro_biblioteca;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnNavCategorias).setOnClickListener(v -> 
            startActivity(new Intent(this, CrudCategorias.class)));
        
        findViewById(R.id.btnNavUsuarios).setOnClickListener(v -> 
            startActivity(new Intent(this, CrudUsuarios.class)));
            
        findViewById(R.id.btnNavLibros).setOnClickListener(v -> 
            startActivity(new Intent(this, CrudLibros.class)));
            
        findViewById(R.id.btnNavPrestamos).setOnClickListener(v -> 
            startActivity(new Intent(this, CrudPrestamos.class)));
    }
}
