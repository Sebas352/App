package com.inforcap.exampledrawerapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;

public class LugaresFragment extends Fragment implements LugarAdapter.OnItemClickListener {

    private RecyclerView recyclerLugares;
    private LugarAdapter adapter;
    private List<Lugar> lugarList;

    public LugaresFragment() {
        // Constructor vacío requerido
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflar el layout del fragmento
        return inflater.inflate(R.layout.fragment_lugares, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerLugares = view.findViewById(R.id.recyclerLugares);
        recyclerLugares.setLayoutManager(new LinearLayoutManager(getContext()));

        lugarList = obtenerLugares();
        adapter = new LugarAdapter(lugarList, this);
        recyclerLugares.setAdapter(adapter);
    }

    private List<Lugar> obtenerLugares() {
        List<Lugar> lugares = new ArrayList<>();

        lugares.add(new Lugar(
                "Villarrica",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: ciudad lacustre a orillas del lago Villarrica, con vista al volcán.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 780 km por Ruta 5 Sur y desvío a Villarrica, entre 9 y 10 horas en auto según el tránsito.\n\n" +
                        "Actividades de verano: playas en el lago, kayak, paseos en lancha, rafting en el río Trancura y trekking en sectores cercanos.\n\n" +
                        "Naturaleza cercana: Lago Villarrica, río Trancura y volcán Villarrica.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Villarrica en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.villarrica,
                -39.2860,
                -72.2270
        ));

        lugares.add(new Lugar(
                "Licanray",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: pueblo turístico a orillas del lago Calafquén, rodeado de bosque y cerros.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 785 km por Ruta 5 Sur y camino desde Loncoche o Villarrica, cerca de 9 a 10 horas en auto.\n\n" +
                        "Actividades de verano: playas de arena volcánica, kayak, stand up paddle, paseos en lancha y ferias artesanales.\n\n" +
                        "Naturaleza cercana: Lago Calafquén, península de Licanray y miradores con vista al volcán Villarrica.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Licanray en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.licanray,
                -39.4848,
                -72.1630
        ));

        lugares.add(new Lugar(
                "Toltén",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: comuna costera y ribereña en la desembocadura del río Toltén hacia el Pacífico.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 740 km al sur por Ruta 5 y desvío desde Pitrufquén o Freire, cerca de 9 horas en auto.\n\n" +
                        "Actividades de verano: pesca deportiva, paseos en bote por el río y visitas a la costa.\n\n" +
                        "Naturaleza cercana: río Toltén, humedales y playas amplias.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Toltén en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.tolten,
                -39.2266,
                -73.2137
        ));

        lugares.add(new Lugar(
                "Teodoro Schmidt",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: comuna agrícola cercana a la costa, con campos y sectores rurales.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 730 km por Ruta 5 Sur pasando por Temuco y desviando hacia la costa, unas 9 horas en auto.\n\n" +
                        "Actividades de verano: ferias costumbristas, visitas a sectores rurales y playas cercanas.\n\n" +
                        "Naturaleza cercana: zonas de humedal y campos, además del entorno del lago Budi y Hualpín.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Teodoro Schmidt en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.teodoroschmidth,
                -39.0633,
                -73.1694
        ));

        lugares.add(new Lugar(
                "Puerto Saavedra",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: localidad costera donde el río Imperial se encuentra con el océano Pacífico.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 720 km por Ruta 5 Sur hasta Temuco y luego camino hacia la costa, unas 9 horas en auto.\n\n" +
                        "Actividades de verano: playas, paseos por la costanera y observación de atardeceres en la desembocadura.\n\n" +
                        "Naturaleza cercana: río Imperial, humedales y playas abiertas.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Puerto Saavedra en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.ptosaavedra,
                -38.7958,
                -73.3930
        ));

        lugares.add(new Lugar(
                "Cunco",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: comuna precordillerana cercana a ríos y lagos de la zona andina.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 705 km por Ruta 5 Sur pasando por Temuco y desviando hacia Cunco, alrededor de 8,5 a 9 horas en auto.\n\n" +
                        "Actividades de verano: excursiones a ríos, pesca, paseos en bicicleta y visitas a sectores rurales.\n\n" +
                        "Naturaleza cercana: río Allipén y otros afluentes, bosques y vistas hacia la cordillera.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Cunco en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.cunco,
                -38.9333,
                -72.0333
        ));

        lugares.add(new Lugar(
                "Melipeuco",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: comuna cordillerana cercana al Parque Nacional Conguillío y al volcán Llaima.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 720 km por Ruta 5 Sur, pasando por Temuco y Cunco, cerca de 9 horas en auto.\n\n" +
                        "Actividades de verano: trekking en Conguillío, visitas a lagunas de origen volcánico, rafting y MTB.\n\n" +
                        "Naturaleza cercana: Parque Nacional Conguillío, río Truful-Truful y vistas al volcán Llaima.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Melipeuco en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.melipueco,
                -38.8512,
                -71.6926
        ));

        lugares.add(new Lugar(
                "Osorno",
                "Región de Los Lagos",
                "Región: Los Lagos. Zona geográfica: ciudad del valle sur cercana a lagos como Puyehue y Rupanco.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 930 km por Ruta 5 Sur, entre 10 y 11 horas en auto.\n\n" +
                        "Actividades de verano: recorridos urbanos, visitas a parques, termas y lagos de la zona.\n\n" +
                        "Naturaleza cercana: ríos Rahue y Damas, lagos Puyehue y Rupanco y volcanes cercanos.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Osorno en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.osorno,
                -40.5740,
                -73.1330
        ));

        lugares.add(new Lugar(
                "Loncoche",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: ciudad del valle central que sirve como punto de paso hacia balnearios lacustres.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 735 km por Ruta 5 Sur, unas 8,5 a 9 horas en auto.\n\n" +
                        "Actividades de verano: ferias locales, paseos rurales y conexión hacia Licanray, Coñaripe y Villarrica.\n\n" +
                        "Naturaleza cercana: campos agrícolas y acceso a la zona de lagos Araucanía–Los Ríos.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Loncoche en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.loncoche,
                -39.3667,
                -72.6333
        ));

        lugares.add(new Lugar(
                "Coñaripe",
                "Región de Los Ríos",
                "Región: Los Ríos. Zona geográfica: localidad a orillas del lago Calafquén, rodeada de bosque y termas.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 770 km por Ruta 5 Sur y desvío hacia Panguipulli o Licanray, alrededor de 9 horas en auto.\n\n" +
                        "Actividades de verano: playas de lago, deportes náuticos, termas cercanas y trekking.\n\n" +
                        "Naturaleza cercana: lago Calafquén, bosques nativos y miradores cordilleranos.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Coñaripe en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.conaripe,
                -39.6300,
                -72.0330
        ));

        lugares.add(new Lugar(
                "Mehuín",
                "Región de Los Ríos",
                "Región: Los Ríos. Zona geográfica: caleta costera ubicada en la desembocadura del río Lingue hacia el océano Pacífico.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 780 km viajando hacia Valdivia y luego a la costa, cerca de 9,5 horas en auto.\n\n" +
                        "Actividades de verano: playas, gastronomía marina y pesca artesanal.\n\n" +
                        "Naturaleza cercana: río Lingue, humedales costeros y mar abierto.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Mehuín en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.mehuin,
                -39.4340,
                -73.2150
        ));

        lugares.add(new Lugar(
                "Valdivia",
                "Región de Los Ríos",
                "Región: Los Ríos. Zona geográfica: ciudad fluvial donde confluyen varios ríos, cercana a la costa.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 850 km por Ruta 5 Sur, alrededor de 10 horas en auto.\n\n" +
                        "Actividades de verano: paseos en lancha por los ríos, visitas a fuertes costeros, mercados fluviales y rutas gastronómicas.\n\n" +
                        "Naturaleza cercana: ríos Calle-Calle, Valdivia y Cruces, humedales y áreas protegidas.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Valdivia en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.valdivia,
                -39.8196,
                -73.2459
        ));

        lugares.add(new Lugar(
                "Puerto Montt",
                "Región de Los Lagos",
                "Región: Los Lagos. Zona geográfica: ciudad portuaria frente al seno de Reloncaví, puerta de entrada a la Carretera Austral y Chiloé.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 1030 km por Ruta 5 Sur, entre 11 y 12 horas en auto.\n\n" +
                        "Actividades de verano: visitas a Angelmó, excursiones a Chiloé, lagos Llanquihue y Todos los Santos y volcanes cercanos.\n\n" +
                        "Naturaleza cercana: seno de Reloncaví, volcán Osorno, lagos del entorno y áreas costeras.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Puerto Montt en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.ptomontt,
                -41.4717,
                -72.9369
        ));

        lugares.add(new Lugar(
                "Hualpín",
                "Región de La Araucanía",
                "Región: La Araucanía. Zona geográfica: localidad cercana al lago Budi y a la costa, en la comuna de Teodoro Schmidt.\n\n" +
                        "Distancia y tiempo desde Santiago: aprox. 730 km por Ruta 5 Sur y desvíos costeros, cerca de 9 horas en auto.\n\n" +
                        "Actividades de verano: acceso a playas del sector, actividades rurales y visitas al entorno del lago Budi.\n\n" +
                        "Naturaleza cercana: lago Budi, humedales y zonas costeras.\n\n" +
                        "Boletos de bus: puedes comprar pasajes desde Santiago hacia Hualpín en recorrido.cl, kupos.cl y chilepasajes.cl.",
                R.drawable.hualpin,
                -39.0904,
                -73.1803
        ));

        return lugares;
    }
    @Override
    public void onItemClick(Lugar lugar) {
        Intent intent = new Intent(getActivity(), LugarDetailActivity.class);
        intent.putExtra("nombre", lugar.getNombre());
        intent.putExtra("ciudad", lugar.getCiudad());
        intent.putExtra("descripcion", lugar.getDescripcion());
        intent.putExtra("imagen", lugar.getImagenResId());
        intent.putExtra("latitud", lugar.getLatitud());
        intent.putExtra("longitud", lugar.getLongitud());
        startActivity(intent);
    }
}
