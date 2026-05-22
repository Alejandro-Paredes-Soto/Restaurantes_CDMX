package com.example.restaurantes_cdmx.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.restaurantes_cdmx.model.Products;

import java.util.List;
import com.example.restaurantes_cdmx.R;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Products> lista;

    public ProductAdapter(List<Products> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Products p = lista.get(position);

        holder.name.setText(p.getName());
        holder.price.setText("$" + p.getPrice());
        holder.description.setText(p.getDescription());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, price, description;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.nombreProducto);
            price = itemView.findViewById(R.id.precioProducto);
            description = itemView.findViewById(R.id.descripcionProducto);
        }
    }
}