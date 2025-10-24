package com.example.mainactivity;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;

public class ArtistaController {
    private BaseDatos bd;
    private Context c;

    public ArtistaController(Context c) {
        this.bd = new BaseDatos(c, 1);
        this.c = c;
    }

    public void agregarArtista(Artista e) {
        try {
            ContentValues valores = new ContentValues();
            valores.put(DefBD.col_id, e.getNroid());
            valores.put(DefBD.col_nombre, e.getNombre());
            valores.put(DefBD.col_nacionalidad, e.getNacionalidad());
            valores.put(DefBD.col_genero, e.getGenero());

            if (!buscarArtista(e)) {
                SQLiteDatabase sql = bd.getWritableDatabase();
                long id = sql.insert(DefBD.tabla_est, null, valores);
                Toast.makeText(c, "Artista registrado", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(c, "Artista ya existe", Toast.LENGTH_LONG).show();
            }
        } catch (Exception ex) {
            Toast.makeText(c, "Error agregando artista: " + ex.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public boolean buscarArtista(Artista e) {
        String args[] = new String[]{e.getNroid()};
        SQLiteDatabase sql1 = bd.getReadableDatabase();
        Cursor cur = sql1.query(DefBD.tabla_est, null, "NroId=?", args, null, null, null);

        if (cur.getCount() > 0) {
            bd.close();
            return true;
        } else {
            bd.close();
            return false;
        }
    }

    public boolean buscarArtista(String nroid) {
        String args[] = new String[]{nroid};
        SQLiteDatabase sql1 = bd.getReadableDatabase();
        Cursor cur = sql1.query(DefBD.tabla_est, null, "NroId=?", args, null, null, null);

        if (cur.getCount() > 0) {
            bd.close();
            return true;
        } else {
            bd.close();
            return false;
        }
    }

    public Cursor allArtistas() {
        try {
            SQLiteDatabase sql = bd.getReadableDatabase();
            Cursor c = sql.query(DefBD.tabla_est, null, null, null, null, null, null);
            return c;
        } catch (Exception ex) {
            Toast.makeText(c, "Error consultando artistas: " + ex.getMessage(), Toast.LENGTH_LONG).show();
            return null;
        }
    }

    public Cursor allArtistas2() {
        try {
            SQLiteDatabase sql = bd.getReadableDatabase();
            Cursor cur = sql.rawQuery("SELECT NroId AS _id, Nombre, Nacionalidad, Genero FROM " + DefBD.tabla_est + " ORDER BY " + DefBD.col_id, null);
            return cur;
        } catch (Exception ex) {
            Toast.makeText(c, "Error consultando artistas: " + ex.getMessage(), Toast.LENGTH_LONG).show();
            return null;
        }
    }

    public void eliminarArtista(String nroid) {
        try {
            String[] args = {nroid};
            if (!buscarArtista(nroid)) {
                Toast.makeText(c, "Artista no existe", Toast.LENGTH_LONG).show();
            } else {
                SQLiteDatabase sql = bd.getWritableDatabase();
                sql.delete(DefBD.tabla_est, "NroId=?", args);
                Toast.makeText(c, "Artista eliminado", Toast.LENGTH_LONG).show();
            }
        } catch (Exception ex) {
            Toast.makeText(c, "Error eliminando artista: " + ex.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void actualizarArtista(Artista e) {
        try {
            SQLiteDatabase sql = bd.getReadableDatabase();
            String[] args = {e.getNroid()};
            ContentValues valores = new ContentValues();
            valores.put(DefBD.col_nombre, e.getNombre());
            valores.put(DefBD.col_nacionalidad, e.getNacionalidad());
            valores.put(DefBD.col_genero, e.getGenero());

            sql.update(DefBD.tabla_est, valores, "NroId=?", args);
            Toast.makeText(c, "Artista actualizado", Toast.LENGTH_LONG).show();
        } catch (Exception ex) {
            Toast.makeText(c, "Error actualizando artista: " + ex.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}