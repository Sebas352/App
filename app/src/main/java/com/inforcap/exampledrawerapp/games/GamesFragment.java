package com.inforcap.exampledrawerapp.games;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import com.inforcap.exampledrawerapp.R;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GamesFragment extends Fragment {

    private final List<Game> data = new ArrayList<>();
    private final NumberFormat clpFmt = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_games, container, false);

        cargarJuegosCLP(); // carga los 8 juegos

        ListView lv = v.findViewById(R.id.lvGames);
        lv.setAdapter(new GameAdapter(data));

        // padding para que no lo tape el bottom nav
        int pad = (int) (96 * getResources().getDisplayMetrics().density);
        lv.setPadding(lv.getPaddingLeft(), lv.getPaddingTop(), lv.getPaddingRight(), pad);
        lv.setClipToPadding(false);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Game g = data.get(position);

                String priceText = (g.precioClp <= 0) ? "Gratis" : clpFmt.format(g.precioClp);

                Bundle args = new Bundle();
                args.putInt("img", g.bgRes); // FONDO del detalle
                args.putString("titulo", g.titulo);
                args.putString("precio", priceText);
                args.putString("genero", g.genero);
                args.putString("plataforma", g.plataforma);
                args.putString("idiomas", g.idiomas);
                args.putString("tamano", g.tamano);
                args.putString("mando", g.mando);
                args.putString("openworld", g.openWorld);
                args.putString("coop", g.coop);
                args.putString("descripcion", g.descripcion);
                args.putString("reqMin", g.reqMin);
                args.putString("reqRec", g.reqRec);

                GameDetailFragment detail = new GameDetailFragment();
                detail.setArguments(args);

                requireActivity()
                        .getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.frame_container, detail)
                        .addToBackStack(null)
                        .commit();
            }
        });

        return v;
    }
    private void cargarJuegosCLP() {
        data.clear();

        data.add(new Game(
                "Rust", "Supervivencia", "PC (Steam)", 34990,
                "Audio: Inglés · Textos: Español", "25 GB", "Compatible", "Sí", "Cooperativo online",
                "Sobrevive en mundo abierto: recolecta, construye bases y defiéndete de otros jugadores.",
                R.drawable.rust,              // LOGO (lista)
                R.drawable.rust_8,            // FONDO (detalle)
                "CPU i5-4590 • 8 GB RAM • GTX 980 • Win10",
                "CPU i7-9700K • 16 GB RAM • GTX 2080 • SSD"));

        data.add(new Game(
                "Phasmophobia", "Terror/Coop", "PC (Steam)", 12990,
                "Audio: Inglés · Textos: Español", "20 GB", "Compatible", "No", "Cooperativo online",
                "Investiga casas embrujadas con sensores y cámaras; coopera para identificar el fantasma.",
                R.drawable.phasmophobia,      // LOGO
                R.drawable.phasmophobia_6,  // FONDO
                "CPU i5-4590 • 8 GB RAM • GTX 970 • Win10",
                "CPU i7-7700 • 16 GB RAM • GTX 1660 • SSD"));

        data.add(new Game(
                "PUBG: BATTLEGROUNDS", "Battle Royale", "PC (Steam)", 0,
                "Audio: Multi · Textos: Español", "50+ GB", "Compatible", "Sí", "Cooperativo online (escuadras)",
                "Cae en mapas enormes, busca equipo y sobrevive hasta ser el último escuadrón en pie.",
                R.drawable.pubg,              // LOGO
                R.drawable.pubg_7,            // FONDO
                "CPU i5-4430 • 8 GB RAM • GTX 960 • Win10",
                "CPU i5-6600K • 16 GB RAM • GTX 1060 • SSD"));

        data.add(new Game(
                "Forza Horizon 6", "Carreras/Mundo abierto", "PC (Steam)", 59990,
                "Audio: Multi · Textos: Español", "80+ GB", "Compatible", "Sí", "Cooperativo online",
                "Explora un mundo abierto conduciendo y compite en eventos del festival Horizon.",
                R.drawable.forza_horizon_6,   // LOGO
                R.drawable.forza_horizon_6_3, // FONDO
                "CPU i5-8400 • 8 GB RAM • GTX 1060 • Win10",
                "CPU i7-9700K • 16 GB RAM • RTX 2060 • SSD"));

        data.add(new Game(
                "Mortal Kombat 11", "Lucha", "PC (Steam)", 49990,
                "Audio: Multi · Textos: Español", "60 GB", "Compatible", "No", "Multijugador (VS)",
                "Peleas 1v1 con un gran roster, fatalities icónicos y modos offline/online.",
                R.drawable.mortal_kombat_11,      // LOGO
                R.drawable.mortal_kombat_11_5,    // FONDO
                "CPU i5-750 • 8 GB RAM • GTX 960 • Win7/10",
                "CPU i7-3770 • 8 GB RAM • GTX 1060 • SSD"));

        data.add(new Game(
                "Cuphead", "Plataformas/Run & Gun", "PC (Steam)", 19990,
                "Audio: Inglés · Textos: Español", "4 GB", "Compatible", "No", "Cooperativo local",
                "Acción estilo dibujos de los años 30: jefes desafiantes y niveles de precisión.",
                R.drawable.cuphead,           // LOGO
                R.drawable.cuphead1,          // FONDO
                "CPU i3 • 4 GB RAM • Intel HD 4000 • Win7",
                "CPU i5 • 8 GB RAM • GTX 660 • SSD"));

        data.add(new Game(
                "Grand Theft Auto V", "Acción/Mundo abierto", "PC (Steam)", 29990,
                "Audio: Inglés · Textos: Español", "90 GB", "Compatible", "Sí", "Cooperativo online (GTA Online)",
                "Vive Los Santos con misiones, conducción y caos en un mapa gigante; enorme modo online.",
                R.drawable.gta_v,         // LOGO
                R.drawable.gta_v_4,       // FONDO
                "CPU i5-3470 • 8 GB RAM • GTX 660 • Win10",
                "CPU i7-3770 • 16 GB RAM • GTX 1060 • SSD"));

        data.add(new Game(
                "Counter-Strike 2", "FPS Competitivo", "PC (Steam)", 0,
                "Audio: Multi · Textos: Español", "85 GB", "Compatible", "No", "Competitivo online",
                "FPS por rondas: ataque/defensa de objetivos con puntería precisa y estrategia.",
                R.drawable.counter_strike_2,     // LOGO
                R.drawable.counter_strike_2_2,   // FONDO
                "CPU i5-2500 • 8 GB RAM • GTX 1050 • Win10",
                "CPU i7 • 16 GB RAM • GTX 1660 • SSD"));
    }

    // ================== Modelo ==================
    static class Game {
        String titulo, genero, plataforma, idiomas, tamano, mando, openWorld, coop, descripcion;
        String reqMin, reqRec;
        int logoRes;   // para la LISTA
        int bgRes;     // para el DETALLE
        int precioClp;

        Game(String t, String g, String p, int precioClp, String idi, String ta, String ma,
             String ow, String co, String desc, int logoRes, int bgRes, String reqMin, String reqRec) {
            this.titulo = t; this.genero = g; this.plataforma = p; this.precioClp = precioClp;
            this.idiomas = idi; this.tamano = ta; this.mando = ma; this.openWorld = ow;
            this.coop = co; this.descripcion = desc; this.logoRes = logoRes; this.bgRes = bgRes;
            this.reqMin = reqMin; this.reqRec = reqRec;
        }
    }

    // ================== Adapter ==================
    class GameAdapter extends BaseAdapter {
        List<Game> items;
        GameAdapter(List<Game> items) { this.items = items; }
        @Override public int getCount() { return items.size(); }
        @Override public Object getItem(int position) { return items.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View row = convertView;
            if (row == null) row = getLayoutInflater().inflate(R.layout.item_game, parent, false);

            ImageView iv = row.findViewById(R.id.ivGame);
            TextView tvTitle = row.findViewById(R.id.tvGameTitle);
            TextView tvPrice = row.findViewById(R.id.tvGamePrice);
            TextView tvBlurb = row.findViewById(R.id.tvGameBlurb);

            Game g = items.get(position);
            iv.setImageResource(g.logoRes); // LOGO en la lista
            tvTitle.setText(g.titulo);
            tvPrice.setText(g.precioClp <= 0 ? "Gratis" : clpFmt.format(g.precioClp));

            // blurb = primera frase de la descripción
            String blurb = g.descripcion;
            int punto = blurb.indexOf('.');
            if (punto > 0) blurb = blurb.substring(0, punto + 1);
            tvBlurb.setText(blurb);

            return row;
        }
    }
}
