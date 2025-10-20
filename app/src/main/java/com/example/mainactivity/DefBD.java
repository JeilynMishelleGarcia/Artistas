package com.example.mainactivity;


public class DefBD {
    // Nombre de la base de datos
    public static final String nameDb = "Artistas.db";

    // Nombre de la tabla
    public static final String tabla_est = "Artista";

    // Nombres de las columnas
    public static final String col_id = "NroId";
    public static final String col_nombre = "Nombre";
    public static final String col_nacionalidad = "Nacionalidad";
    public static final String col_genero = "Genero";

    // Sentencia SQL de creación
    public static final String create_tabla_est =
            "CREATE TABLE " + tabla_est + " (" +
                    col_id + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    col_nombre + " TEXT, " +
                    col_nacionalidad + " TEXT, " +
                    col_genero + " TEXT)";
}

