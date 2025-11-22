package com.inforcap.exampledrawerapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ProfileFragment extends Fragment {

    private EditText etNombre, etApellido, etCorreo, etTelefono, etEdad;
    private Button btnEnviar;
    private static final String PREFS_NAME = "perfil_prefs";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Referencias UI
        etNombre = view.findViewById(R.id.etNombre);
        etApellido = view.findViewById(R.id.etApellido);
        etCorreo = view.findViewById(R.id.etCorreo);
        etTelefono = view.findViewById(R.id.etTelefono);
        etEdad = view.findViewById(R.id.etEdad);
        btnEnviar = view.findViewById(R.id.btnEnviar);

        // Acción del botón
        btnEnviar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String apellido = etApellido.getText().toString().trim();
            String correo = etCorreo.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();
            String edad = etEdad.getText().toString().trim();

            try {
                // Crear objeto JSON para el usuario
                JSONObject user = new JSONObject();
                user.put("nombre", nombre);
                user.put("apellido", apellido);
                user.put("correo", correo);
                user.put("telefono", telefono);
                user.put("edad", edad);

                // Cargar lista existente
                SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
                String json = prefs.getString("usuarios", "[]");
                JSONArray arr = new JSONArray(json);

                // Agregar nuevo usuario
                arr.put(user);

                // Guardar lista actualizada
                prefs.edit().putString("usuarios", arr.toString()).apply();

                // Confirmación
                Toast.makeText(getActivity(), "Usuario guardado", Toast.LENGTH_SHORT).show();

                // Limpiar campos
                etNombre.setText("");
                etApellido.setText("");
                etCorreo.setText("");
                etTelefono.setText("");
                etEdad.setText("");

            } catch (JSONException e) {
                e.printStackTrace();
                Toast.makeText(getActivity(), "Error al guardar", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}



