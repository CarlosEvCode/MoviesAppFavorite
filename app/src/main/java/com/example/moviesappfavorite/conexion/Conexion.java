package com.example.moviesappfavorite.conexion;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Conexion extends SQLiteOpenHelper {

    // Constantes
    private static final String NOMBRE_DB = "PELICULAS";
    private static final int VERSION_DB = 1;
    private static final String TABLA_PELIS = "create table peliculas (idpelicula INTEGER NOT NULL,titulo TEXT NOT NULL,duracion INTEGER NOT NULL,alanzamiento INTEGER NOT NULL,sinopsis TEXT NOT NULL,genero TEXT NOT NULL,PRIMARY KEY (idpelicula AUTOINCREMENT))";

    public Conexion(@Nullable Context context) {
        super(context, NOMBRE_DB, null, VERSION_DB);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLA_PELIS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS peliculas");
        db.execSQL(TABLA_PELIS);
    }
}
