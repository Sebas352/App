package com.inforcap.exampledrawerapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LugarAdapter extends RecyclerView.Adapter<LugarAdapter.LugarViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Lugar lugar);
    }

    private final List<Lugar> lugares;
    private final OnItemClickListener listener;

    public LugarAdapter(List<Lugar> lugares, OnItemClickListener listener) {
        this.lugares = lugares;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LugarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lugar, parent, false);
        return new LugarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LugarViewHolder holder, int position) {
        Lugar lugar = lugares.get(position);
        holder.bind(lugar, listener);
    }

    @Override
    public int getItemCount() {
        return lugares.size();
    }

    static class LugarViewHolder extends RecyclerView.ViewHolder {

        ImageView imgLugar;
        TextView txtNombre;
        TextView txtCiudad;
        TextView txtDescripcion;

        public LugarViewHolder(@NonNull View itemView) {
            super(itemView);
            imgLugar = itemView.findViewById(R.id.imgLugar);
            txtNombre = itemView.findViewById(R.id.textNombreLugar);
            txtCiudad = itemView.findViewById(R.id.textCiudadLugar);
            txtDescripcion = itemView.findViewById(R.id.textDescripcionLugar);
        }

        public void bind(final Lugar lugar, final OnItemClickListener listener) {
            imgLugar.setImageResource(lugar.getImagenResId());
            txtNombre.setText(lugar.getNombre());
            txtCiudad.setText(lugar.getCiudad());
            txtDescripcion.setText(lugar.getDescripcion());

            itemView.setOnClickListener(v -> listener.onItemClick(lugar));
        }
    }
}
