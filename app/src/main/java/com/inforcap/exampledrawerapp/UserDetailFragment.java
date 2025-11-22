package com.inforcap.exampledrawerapp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class UserDetailFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_user_detail, container, false);

        TextView tvNombre = v.findViewById(R.id.tvDetNombre);
        TextView tvApellido = v.findViewById(R.id.tvDetApellido);
        TextView tvCorreo = v.findViewById(R.id.tvDetCorreo);
        TextView tvTelefono = v.findViewById(R.id.tvDetTelefono);
        TextView tvEdad = v.findViewById(R.id.tvDetEdad);

        Bundle args = getArguments();
        if (args != null) {
            tvNombre.setText("Nombre: " + args.getString("nombre", ""));
            tvApellido.setText("Apellido: " + args.getString("apellido", ""));
            tvCorreo.setText("Correo: " + args.getString("correo", ""));
            tvTelefono.setText("Teléfono: " + args.getString("telefono", ""));
            tvEdad.setText("Edad: " + args.getString("edad", ""));
        }

        return v;
    }
}
