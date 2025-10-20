package com.example.mainactivity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

public class ListadoActivity extends AppCompatActivity {

    ListView listado;
    ArtistaController artistaController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listado);

        listado = findViewById(R.id.lstlistado);
        artistaController = new ArtistaController(this);

        Cursor c = artistaController.allArtistas2();
        ArtistaCursorAdapter ecursor = new ArtistaCursorAdapter(this, c, false);
        listado.setAdapter(ecursor);

        listado.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TextView cod = view.findViewById(R.id.txtcodigo);
                TextView nombre = view.findViewById(R.id.txtnombre);
                TextView nac = view.findViewById(R.id.txtnacionalidad);
                TextView gen = view.findViewById(R.id.txtgenero);

                Toast.makeText(
                        getApplicationContext(),
                        cod.getText().toString() + ", " +
                                nombre.getText().toString() + ", " +
                                nac.getText().toString() + ", " +
                                gen.getText().toString(),
                        Toast.LENGTH_LONG
                ).show();

                Intent i = new Intent(getApplicationContext(), EdicionActivity.class);
                i.putExtra("codigo", cod.getText().toString());
                i.putExtra("nombre", nombre.getText().toString());
                i.putExtra("nacionalidad", nac.getText().toString());
                i.putExtra("genero", gen.getText().toString());
                startActivity(i);
            }
        });
    }
}