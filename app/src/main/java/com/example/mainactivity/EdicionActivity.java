package com.example.mainactivity;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class EdicionActivity extends AppCompatActivity {

    EditText nroid, nombre, nacionalidad, genero;
    Button actualizar, eliminar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edicion);

        Intent i = getIntent();
        String id = i.getStringExtra("número id");
        String nom = i.getStringExtra("nombre");
        String nac = i.getStringExtra("nacionalidad");
        String gen = i.getStringExtra("genero");

        nroid = findViewById(R.id.edtnroid);
        nombre = findViewById(R.id.edtnom);
        nacionalidad = findViewById(R.id.edtnac);
        genero = findViewById(  R.id.edtgen);
        actualizar = findViewById(R.id.btnactualizar);
        eliminar = findViewById(R.id.btneliminar);

        nroid.setText(id);
        nroid.setEnabled(false);
        nombre.setText(nom);
        nacionalidad.setText(nac);
        genero.setText(gen);

        eliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(EdicionActivity.this);

                builder.setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        ArtistaController ec = new ArtistaController(getApplication());
                        ec.eliminarArtista(nroid.getText().toString());
                        Intent i = new Intent(getApplicationContext(), ListadoActivity.class);
                        startActivity(i);
                    }
                });

                builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                    }
                });

                builder.setMessage("¿Está seguro de eliminar el registro?")
                        .setTitle("Confirmación");
                builder.show();
            }
        });

        actualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Artista e = new Artista(
                        nroid.getText().toString(),
                        nombre.getText().toString(),
                        nacionalidad.getText().toString(),
                        genero.getText().toString()
                );

                ArtistaController ec = new ArtistaController(getApplication());
                ec.actualizarArtista(e);

                Intent i = new Intent(getApplicationContext(), ListadoActivity.class);
                startActivity(i);
            }
        });
    }
}