package com.example.moviesappfavorite.datos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.moviesappfavorite.conexion.Conexion;
import com.example.moviesappfavorite.entidades.Pelicula;

import java.util.ArrayList;

public class PeliculaDAO {

    private Conexion conexion;

    public PeliculaDAO(Context context) {
        conexion = new Conexion(context);
    }

    public long agregarPelicula(Pelicula pelicula) {
        SQLiteDatabase db = conexion.getWritableDatabase();
        long idpelicula = -1;

        if (db != null) {
            ContentValues parametros = new ContentValues();
            parametros.put("titulo", pelicula.getTitulo());
            parametros.put("sinopsis", pelicula.getSinopsis());
            parametros.put("genero", pelicula.getGenero());
            parametros.put("duracion", pelicula.getDuracionMin());
            parametros.put("alanzamiento", pelicula.getLanzamiento());

            idpelicula = db.insert("peliculas", "idpelicula", parametros);
            db.close();
        }
        return idpelicula;
    }

    public ArrayList<Pelicula> listarPelis() {
        SQLiteDatabase db = conexion.getReadableDatabase();
        ArrayList<Pelicula> lista = new ArrayList<>();
        Pelicula peliInfo;

        Cursor cursor = db.rawQuery("SELECT * FROM peliculas", null);

        while (cursor.moveToNext()) {
            peliInfo = new Pelicula();
            peliInfo.setIdpelicula(cursor.getInt(0));
            peliInfo.setTitulo(cursor.getString(1));
            peliInfo.setDuracionMin(cursor.getInt(2));
            peliInfo.setLanzamiento(cursor.getInt(3));
            peliInfo.setSinopsis(cursor.getString(4));
            peliInfo.setGenero(cursor.getString(5));

            lista.add(peliInfo);
        }

        cursor.close();
        db.close();
        return lista;
    }

    public int eliminarPelicula(int idpelicula) {
        SQLiteDatabase db = conexion.getWritableDatabase();
        String[] parametros = { String.valueOf(idpelicula) };

        int eliminados = db.delete("peliculas", "idpelicula=?", parametros);
        db.close();

        return eliminados;
    }

    public Pelicula buscarPelicula(int id) {
        SQLiteDatabase db = conexion.getReadableDatabase();
        Pelicula peliInfo = null;
        String[] parametros = { String.valueOf(id) };
        String[] camposObtener = { "titulo", "duracion", "alanzamiento", "sinopsis", "genero" };

        try {
            Cursor resultado = db.query("peliculas", camposObtener, "idpelicula=?", parametros, null, null, null);
            if (resultado.moveToFirst()) {
                peliInfo = new Pelicula();
                peliInfo.setTitulo(resultado.getString(0));
                peliInfo.setDuracionMin(resultado.getInt(1));
                peliInfo.setLanzamiento(resultado.getInt(2));
                peliInfo.setSinopsis(resultado.getString(3));
                peliInfo.setGenero(resultado.getString(4));
            }
            resultado.close();
        } catch (Exception err) {
            Log.d("Error Busqueda", err.toString());
        }
        db.close();
        return peliInfo;
    }

    public boolean actualizarPelicula(Pelicula pelicula) {
        SQLiteDatabase db = conexion.getWritableDatabase();
        String[] paramConsulta = { String.valueOf(pelicula.getIdpelicula()) };
        ContentValues parametros = new ContentValues();

        parametros.put("titulo", pelicula.getTitulo());
        parametros.put("sinopsis", pelicula.getSinopsis());
        parametros.put("genero", pelicula.getGenero());
        parametros.put("duracion", pelicula.getDuracionMin());
        parametros.put("alanzamiento", pelicula.getLanzamiento());

        int filasAfectadas = db.update("peliculas", parametros, "idpelicula=?", paramConsulta);
        db.close();

        return filasAfectadas > 0;
    }
}
