package com.example.moviesappfavorite;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.moviesappfavorite.datos.PeliculaDAO;
import com.example.moviesappfavorite.entidades.Pelicula;

public class Detalle extends AppCompatActivity {

    TextView txtIdDetalle, txtTituloDetalle, txtDuracionDetalle, txtLanzamientoDetalle, txtSinopsisDetalle, txtGeneroDetalle;
    Button btnVolverDetalle;
    Context context = this;
    PeliculaDAO acceso;
    int idpelicula = -1;

    private void loadUI() {
        txtIdDetalle = findViewById(R.id.txtIdDetalle);
        txtTituloDetalle = findViewById(R.id.txtTituloDetalle);
        txtDuracionDetalle = findViewById(R.id.txtDuracionDetalle);
        txtLanzamientoDetalle = findViewById(R.id.txtLanzamientoDetalle);
        txtSinopsisDetalle = findViewById(R.id.txtSinopsisDetalle);
        txtGeneroDetalle = findViewById(R.id.txtGeneroDetalle);
        btnVolverDetalle = findViewById(R.id.btnVolverDetalle);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            /*v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);*/
            return insets;
        });

        loadUI();
        acceso = new PeliculaDAO(this);

        // Obtener ID del intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            idpelicula = extras.getInt("idpelicula");
            cargarDatos();
        }

        btnVolverDetalle.setOnClickListener(v -> finish());
    }

    private void cargarDatos() {
        Pelicula peli = acceso.buscarPelicula(idpelicula);
        if (peli != null) {
            txtIdDetalle.setText(String.valueOf(idpelicula));
            txtTituloDetalle.setText(peli.getTitulo());
            txtDuracionDetalle.setText(peli.getDuracionMin() + " minutos");
            txtLanzamientoDetalle.setText(String.valueOf(peli.getLanzamiento()));
            txtSinopsisDetalle.setText(peli.getSinopsis());
            txtGeneroDetalle.setText(peli.getGenero());
        } else {
            notificar("No se encontró la película");
            finish();
        }
    }

    private void notificar(String mensaje) {
        Toast.makeText(context, mensaje, Toast.LENGTH_LONG).show();
    }
}