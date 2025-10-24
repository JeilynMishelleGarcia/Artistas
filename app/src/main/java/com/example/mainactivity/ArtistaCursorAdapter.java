package com.example.mainactivity;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.TextView;

public class ArtistaCursorAdapter extends CursorAdapter {
    public ArtistaCursorAdapter(Context context, Cursor c, boolean autoRequery) {
        super(context, c, autoRequery);
    }

    @Override
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        return LayoutInflater.from(context).inflate(R.layout.fila_artista, parent, false);
    }

    @Override
    public void bindView(View view, Context context, Cursor cursor) {
        TextView id = view.findViewById(R.id.txtnroid);
        TextView nom = view.findViewById(R.id.txtnombre);
            TextView nac = view.findViewById(R.id.txtnacionalidad);
        TextView gen = view.findViewById(R.id.txtgenero);

        String nroid = cursor.getString(0);
        String nombre = cursor.getString(1);
        String genero = cursor.getString(2);
        String nacionalidad = cursor.getString(3);


        id.setText(nroid);
        nom.setText(nombre);
        nac.setText(nacionalidad);
        gen.setText(genero);
    }
}