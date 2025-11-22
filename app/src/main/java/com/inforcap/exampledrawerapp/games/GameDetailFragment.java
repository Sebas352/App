package com.inforcap.exampledrawerapp.games;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.inforcap.exampledrawerapp.R;

public class GameDetailFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_game_detail, container, false);

        ImageView ivBg = v.findViewById(R.id.ivDetBg);

        TextView tvTitle      = v.findViewById(R.id.tvDetGameTitle);
        TextView tvPrice      = v.findViewById(R.id.tvDetGamePrice);
        TextView tvGenre      = v.findViewById(R.id.tvDetGameGenre);
        TextView tvPlatform   = v.findViewById(R.id.tvDetGamePlatform);
        TextView tvLang       = v.findViewById(R.id.tvDetGameLang);
        TextView tvSize       = v.findViewById(R.id.tvDetGameSize);
        TextView tvController = v.findViewById(R.id.tvDetGameController);
        TextView tvOpenWorld  = v.findViewById(R.id.tvDetGameOpenWorld);
        TextView tvCoop       = v.findViewById(R.id.tvDetGameCoop);
        TextView tvDesc       = v.findViewById(R.id.tvDetGameDesc);
        TextView tvReqMin     = v.findViewById(R.id.tvDetReqMin);
        TextView tvReqRec     = v.findViewById(R.id.tvDetReqRec);

        Bundle a = getArguments();
        if (a != null) {
            int img = a.getInt("img", 0);
            if (img != 0) ivBg.setImageResource(img);

            tvTitle.setText(a.getString("titulo", ""));
            tvPrice.setText(a.getString("precio", ""));
            tvGenre.setText("Género: " + a.getString("genero", ""));
            tvPlatform.setText("Plataforma: " + a.getString("plataforma", ""));
            tvLang.setText("Idiomas: " + a.getString("idiomas", ""));
            tvSize.setText("Tamaño aprox.: " + a.getString("tamano", ""));
            tvController.setText("Soporte mando: " + a.getString("mando", ""));
            tvOpenWorld.setText("Mundo abierto: " + a.getString("openworld", ""));
            tvCoop.setText("Cooperativo: " + a.getString("coop", ""));
            tvDesc.setText("📖 " + a.getString("descripcion", ""));

            tvReqMin.setText("⚙️ Requisitos mínimos:\n" + a.getString("reqMin", "No disponible"));
            tvReqRec.setText("🚀 Requisitos recomendados:\n" + a.getString("reqRec", "No disponible"));
        }

        return v;
    }
}



