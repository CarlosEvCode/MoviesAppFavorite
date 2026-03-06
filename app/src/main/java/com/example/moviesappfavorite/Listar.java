package com.example.moviesappfavorite;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.moviesappfavorite.datos.PeliculaDAO;
import com.example.moviesappfavorite.entidades.Pelicula;

import java.util.ArrayList;

public class Listar extends AppCompatActivity {

    ListView lsvPeliculas;
    Context context = this;
    PeliculaDAO acceso;

    ArrayList<Pelicula> listaPeliculas;
    ArrayList<String> listaFinal;

    private void loadUI() {
        lsvPeliculas = findViewById(R.id.lsvPeliculas);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            /*v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);*/
            return insets;
        });
        loadUI();

        acceso = new PeliculaDAO(this);
        obtenerDatos();

        lsvPeliculas.setOnItemClickListener((parent, view, position, id) -> {
            int idPeli = listaPeliculas.get(position).getIdpelicula();
            Intent intent = new Intent(context, Detalle.class);
            intent.putExtra("idpelicula", idPeli);
            startActivity(intent);
        });
    }

    private void obtenerDatos() {
        listaPeliculas = acceso.listarPelis();
        listaFinal = new ArrayList<>();

        Log.i("Total peliculas:", String.valueOf(listaPeliculas.size()));

        for (int i = 0; i < listaPeliculas.size(); i++) {
            Pelicula peli = listaPeliculas.get(i);
            listaFinal.add(peli.getIdpelicula() + ". " + peli.getTitulo() + " (" + peli.getLanzamiento() + ")");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_list_item_1, listaFinal);
        lsvPeliculas.setAdapter(adapter);
    }
}