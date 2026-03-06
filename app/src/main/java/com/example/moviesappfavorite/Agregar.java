package com.example.moviesappfavorite;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.moviesappfavorite.datos.PeliculaDAO;
import com.example.moviesappfavorite.entidades.Pelicula;

public class Agregar extends AppCompatActivity {
    EditText edtTitulo, edtDuracion, edtLanzamiento, edtSinopsis, edtGenero;
    Button btnGuardarPelicula;
    Context context = this;
    PeliculaDAO acceso;

    private void loadUI() {
        edtTitulo = findViewById(R.id.edtTitulo);
        edtDuracion = findViewById(R.id.edtDuracion);
        edtLanzamiento = findViewById(R.id.edtLanzamiento);
        edtSinopsis = findViewById(R.id.edtSinopsis);
        edtGenero = findViewById(R.id.edtGenero);
        btnGuardarPelicula = findViewById(R.id.btnGuardarPelicula);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_agregar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            return insets;
        });
        loadUI();
        acceso = new PeliculaDAO(context);
        btnGuardarPelicula.setOnClickListener(v -> {
            agregar();
        });

    }

    private void agregar() {
        String titulo, sinopsis, genero;
        int duracion, lanzamiento;

        if (edtTitulo.getText().toString().isEmpty()) {
            edtTitulo.setError("Completar");
            edtTitulo.requestFocus();
            return;
        }
        if (edtDuracion.getText().toString().isEmpty()) {
            edtDuracion.setError("Completar");
            edtDuracion.requestFocus();
            return;
        }
        if (edtLanzamiento.getText().toString().isEmpty()) {
            edtLanzamiento.setError("Completar");
            edtLanzamiento.requestFocus();
            return;
        }
        if (edtSinopsis.getText().toString().isEmpty()) {
            edtSinopsis.setError("Completar");
            edtSinopsis.requestFocus();
            return;
        }
        if (edtGenero.getText().toString().isEmpty()) {
            edtGenero.setError("Completar");
            edtGenero.requestFocus();
            return;
        }

        // Asignar variables
        titulo = edtTitulo.getText().toString();
        sinopsis = edtSinopsis.getText().toString();
        genero = edtGenero.getText().toString();
        duracion = Integer.parseInt(edtDuracion.getText().toString());
        lanzamiento = Integer.parseInt(edtLanzamiento.getText().toString());

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Agregar pelicula");
        builder.setMessage("¿Está seguro de agregar?");

        builder.setPositiveButton("Si", (dialog, witch) -> {
            long idgenerado = acceso.agregarPelicula(new Pelicula(titulo, sinopsis, genero, duracion, lanzamiento));

            if (idgenerado == -1) {
                Toast.makeText(getApplicationContext(), "No se pudo guardar", Toast.LENGTH_LONG).show();
                return;
            }

            Toast.makeText(getApplicationContext(), "Guardado con ID: " + String.valueOf(idgenerado), Toast.LENGTH_LONG).show();
        });

        builder.setNegativeButton("No", null);

        AlertDialog dialog = builder.create();
        dialog.show();

    }
}