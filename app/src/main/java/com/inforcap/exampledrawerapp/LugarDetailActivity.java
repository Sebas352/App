package com.inforcap.exampledrawerapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LugarDetailActivity extends AppCompatActivity {

    private ImageView imgLugarDetail;
    private TextView textNombreLugarDetail;
    private TextView txtCiudadDetalle;
    private TextView txtDescripcionLugarDetail;
    private Button btnBackLugar;
    private Button btnVerMapa;

    private double lat;
    private double lng;
    private String nombre;
    private String ciudad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lugar_detail);

        imgLugarDetail = findViewById(R.id.imgLugarDetail);
        textNombreLugarDetail = findViewById(R.id.textNombreLugarDetail);
        txtCiudadDetalle = findViewById(R.id.txtCiudadDetalle);
        txtDescripcionLugarDetail = findViewById(R.id.txtDescripcionLugarDetail);
        btnBackLugar = findViewById(R.id.btnBackLugar);
        btnVerMapa = findViewById(R.id.btnVerMapa);

        Intent intent = getIntent();
        if (intent != null) {
            nombre = intent.getStringExtra("nombre");
            ciudad = intent.getStringExtra("ciudad");
            String descripcion = intent.getStringExtra("descripcion");
            int imagenResId = intent.getIntExtra("imagen", 0);
            lat = intent.getDoubleExtra("latitud", 0);
            lng = intent.getDoubleExtra("longitud", 0);

            textNombreLugarDetail.setText(nombre);
            txtCiudadDetalle.setText(ciudad);
            txtDescripcionLugarDetail.setText(descripcion);

            if (imagenResId != 0) {
                imgLugarDetail.setImageResource(imagenResId);
            }
        }

        btnBackLugar.setOnClickListener(v -> finish());

        btnVerMapa.setOnClickListener(v -> {
            String label = nombre + " - " + ciudad;
            Uri gmmIntentUri = Uri.parse(
                    "geo:" + lat + "," + lng +
                            "?q=" + lat + "," + lng + "(" + Uri.encode(label) + ")"
            );
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });
    }
}
