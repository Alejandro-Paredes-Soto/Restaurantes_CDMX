package com.example.restaurantes_cdmx.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.restaurantes_cdmx.R;
import com.example.restaurantes_cdmx.RestaurantDetailActivity;
import com.example.restaurantes_cdmx.model.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantAdapter extends RecyclerView.Adapter<RestaurantAdapter.ViewHolder> implements Filterable {

    private List<Restaurant> lista;
    private List<Restaurant> listaCompleta;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position, Restaurant restaurant);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public RestaurantAdapter(List<Restaurant> lista) {
        this.lista = lista;
        this.listaCompleta = new ArrayList<>(lista);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtDireccion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtDireccion = itemView.findViewById(R.id.txtDireccion);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.restaurant_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Restaurant restaurant = lista.get(position);
        holder.txtNombre.setText(restaurant.getName());
        holder.txtDireccion.setText(restaurant.getAddress());

        // Click normal
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(position, restaurant);
        });

        holder.itemView.setOnLongClickListener(v -> {
            String[] opciones = {"Comida", "Bebidas", "Complementos"};
            new AlertDialog.Builder(v.getContext())
                    .setTitle("Menú de: " + restaurant.getName())
                    .setItems(opciones, (dialog, which) -> {
                        Intent intent = new Intent(v.getContext(), RestaurantDetailActivity.class);
                        intent.putExtra("tab", which);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        v.getContext().startActivity(intent);
                    })
                    .show();
            return true;
        });
    }

    @Override
    public int getItemCount() { return lista.size(); }

    @Override
    public Filter getFilter() {
        return filtro;
    }

    private Filter filtro = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Restaurant> listaFiltrada = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                listaFiltrada.addAll(listaCompleta);
            } else {
                String filtroPattern = constraint.toString().toLowerCase().trim();
                for (Restaurant restaurant : listaCompleta) {
                    if (restaurant.getName().toLowerCase().contains(filtroPattern)) {
                        listaFiltrada.add(restaurant);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = listaFiltrada;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            lista.clear();
            lista.addAll((List<Restaurant>) results.values);
            notifyDataSetChanged();
        }
    };
}