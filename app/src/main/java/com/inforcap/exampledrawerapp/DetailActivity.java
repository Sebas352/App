package com.inforcap.exampledrawerapp;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetailActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private TextView textViewMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);   // usa activity_detail.xml

        // Enlazar vistas
        toolbar = findViewById(R.id.toolbar);
        textViewMensaje = findViewById(R.id.textViewMensaje);

        // Configurar toolbar como ActionBar
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Detalle");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // flecha atrás
        }

        // Texto que llega desde CarsFragment (la marca de auto)
        String elemento = getIntent().getStringExtra("marca");
        if (elemento == null) {
            elemento = "Dato no recibido";
        }

        textViewMensaje.setText("El elemento que seleccionaste es: " + elemento);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Manejar clic en la flecha de volver
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
