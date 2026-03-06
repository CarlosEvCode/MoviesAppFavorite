package com.example.moviesappfavorite;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnAgregar,btnListar,btnBuscar;

    private void loadUI(){
        btnAgregar = findViewById(R.id.btnAgregar);
        btnListar = findViewById(R.id.btnListar);
        btnBuscar = findViewById(R.id.btnBuscar);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            /*v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);*/
            return insets;
        });
        loadUI();

        btnAgregar.setOnClickListener(v -> { startActivity(new Intent(getApplicationContext(),Agregar.class)); });
        btnListar.setOnClickListener(v -> { startActivity(new Intent(getApplicationContext(),Listar.class)); });
        btnBuscar.setOnClickListener(v -> { startActivity(new Intent(getApplicationContext(),Buscar.class)); });
    }
}