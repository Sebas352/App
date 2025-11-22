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
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class RegistroFragment extends Fragment {

    private static final String PREFS_NAME = "perfil_prefs";
    private ArrayList<JSONObject> usuarios;
    private UsuarioAdapter adapter;
    private ListView listView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_registro, container, false);
        listView = view.findViewById(R.id.listUsuarios);
        usuarios = new ArrayList<>();

        SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString("usuarios", "[]");

        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                usuarios.add(arr.getJSONObject(i));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        adapter = new UsuarioAdapter(requireContext(), usuarios);
        listView.setAdapter(adapter);

        if (usuarios.isEmpty()) {
            Toast.makeText(getActivity(), "No hay usuarios registrados", Toast.LENGTH_SHORT).show();
        }

        listView.setOnItemClickListener((parent, view1, position, id) -> {
            JSONObject sel = usuarios.get(position);

            Bundle args = new Bundle();
            args.putString("nombre", sel.optString("nombre", ""));
            args.putString("apellido", sel.optString("apellido", ""));
            args.putString("correo", sel.optString("correo", ""));
            args.putString("telefono", sel.optString("telefono", ""));
            args.putString("edad", sel.optString("edad", ""));

            UserDetailFragment detalle = new UserDetailFragment();
            detalle.setArguments(args);

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.frame_container, detalle)
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }

    static class UsuarioAdapter extends ArrayAdapter<JSONObject> {
        private final LayoutInflater inflater;

        public UsuarioAdapter(@NonNull Context context, ArrayList<JSONObject> datos) {
            super(context, 0, datos);
            inflater = LayoutInflater.from(context);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null) {
                convertView = inflater.inflate(R.layout.item_usuario, parent, false);
            }

            TextView tvNombre = convertView.findViewById(R.id.tvNombreItem);
            TextView tvCorreo = convertView.findViewById(R.id.tvCorreoItem);

            JSONObject obj = getItem(position);
            if (obj != null) {
                tvNombre.setText(obj.optString("nombre", "") + " " + obj.optString("apellido", ""));
                tvCorreo.setText(obj.optString("correo", ""));
            }

            return convertView;
        }
    }
}
