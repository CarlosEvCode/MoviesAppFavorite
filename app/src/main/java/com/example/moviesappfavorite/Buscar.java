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

public class Buscar extends AppCompatActivity {
    EditText edtBuscado, edtTituloQ, edtDuracionQ, edtLanzamientoQ, edtSinopsisQ, edtGeneroQ;
    Button btnBuscarID, btnEliminarPelicula, btnActualizarPelicula;
    Context context = this;
    PeliculaDAO acceso;
    int idbuscado = -1;
    boolean encontrado = false;

    private void loadUI() {
        edtBuscado = findViewById(R.id.edtBuscado);
        edtTituloQ = findViewById(R.id.edtTituloQ);
        edtDuracionQ = findViewById(R.id.edtDuracionQ);
        edtLanzamientoQ = findViewById(R.id.edtLanzamientoQ);
        edtSinopsisQ = findViewById(R.id.edtSinopsisQ);
        edtGeneroQ = findViewById(R.id.edtGeneroQ);

        btnBuscarID = findViewById(R.id.btnBuscarID);
        btnEliminarPelicula = findViewById(R.id.btnEliminarPelicula);
        btnActualizarPelicula = findViewById(R.id.btnActualizarPelicula);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_buscar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            /*v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);*/
            return insets;
        });

        loadUI();
        acceso = new PeliculaDAO(this);

        btnBuscarID.setOnClickListener(v -> encontrarPelicula());
        btnEliminarPelicula.setOnClickListener(v -> eliminarPelicula());
        btnActualizarPelicula.setOnClickListener(v -> actualizarPelicula());
    }

    private void actualizarPelicula() {
        if (idbuscado == -1) {
            notificar("No indico un ID");
            edtBuscado.requestFocus();
            return;
        }
        if (!encontrado) {
            notificar("No existe esta película");
            edtBuscado.requestFocus();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Actualizar");
        builder.setMessage("¿Está seguro de actualizar los datos?");

        builder.setPositiveButton("Si", (dialog, which) -> {
            Pelicula pelicula = new Pelicula();
            pelicula.setIdpelicula(idbuscado);
            pelicula.setTitulo(edtTituloQ.getText().toString());
            pelicula.setDuracionMin(Integer.parseInt(edtDuracionQ.getText().toString()));
            pelicula.setLanzamiento(Integer.parseInt(edtLanzamientoQ.getText().toString()));
            pelicula.setSinopsis(edtSinopsisQ.getText().toString());
            pelicula.setGenero(edtGeneroQ.getText().toString());

            if (acceso.actualizarPelicula(pelicula)) {
                notificar("Datos actualizados correctamente");
            } else {
                notificar("Error al actualizar");
            }
        });
        builder.setNegativeButton("No", null);

        builder.create().show();
    }

    private void encontrarPelicula() {
        if (edtBuscado.getText().toString().isEmpty()) {
            edtBuscado.setError("Ingrese un ID");
            edtBuscado.requestFocus();
            return;
        }

        idbuscado = Integer.parseInt(edtBuscado.getText().toString());
        Pelicula peliBuscada = acceso.buscarPelicula(idbuscado);

        if (peliBuscada != null) {
            encontrado = true;
            edtTituloQ.setText(peliBuscada.getTitulo());
            edtDuracionQ.setText(String.valueOf(peliBuscada.getDuracionMin()));
            edtLanzamientoQ.setText(String.valueOf(peliBuscada.getLanzamiento()));
            edtSinopsisQ.setText(peliBuscada.getSinopsis());
            edtGeneroQ.setText(peliBuscada.getGenero());
        } else {
            encontrado = false;
            resetUI();
            notificar("No encontrado");
        }
    }

    private void eliminarPelicula() {
        if (idbuscado == -1) {
            notificar("No indico un ID");
            edtBuscado.requestFocus();
            return;
        }
        if (!encontrado) {
            notificar("No existe esta película");
            edtBuscado.requestFocus();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Eliminar");
        builder.setMessage("¿Está seguro de eliminar?");

        builder.setPositiveButton("Si", (dialog, which) -> {
            if (acceso.eliminarPelicula(idbuscado) > 0) {
                resetUI();
                encontrado = false;
                idbuscado = -1;
                edtBuscado.setText("");
                edtBuscado.requestFocus();
                notificar("Eliminada");
            }
        });
        builder.setNegativeButton("No", null);

        builder.create().show();
    }

    private void notificar(String mensaje) {
        Toast.makeText(context, mensaje, Toast.LENGTH_LONG).show();
    }

    private void resetUI() {
        edtTituloQ.setText(null);
        edtDuracionQ.setText(null);
        edtLanzamientoQ.setText(null);
        edtSinopsisQ.setText(null);
        edtGeneroQ.setText(null);
    }
}