package com.example.restaurantes_cdmx.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.example.restaurantes_cdmx.R;
import com.example.restaurantes_cdmx.model.Products;
import java.util.ArrayList;
import java.util.List;

public class MenuAdapter extends ArrayAdapter<Products> implements Filterable {

    private List<Products> listaCompleta;

    public MenuAdapter(Context context, List<Products> productos) {
        super(context, 0, productos);
        this.listaCompleta = new ArrayList<>(productos); // Guardamos una copia original
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_menu, parent, false);
        }

        Products producto = getItem(position);

        TextView txtNombre = convertView.findViewById(R.id.txtItemName);
        TextView txtPrecio = convertView.findViewById(R.id.txtItemPrice);

        txtNombre.setText(producto.getName());
        txtPrecio.setText("$" + producto.getPrice());

        return convertView;
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                List<Products> listaFiltrada = new ArrayList<>();

                if (constraint == null || constraint.length() == 0) {
                    listaFiltrada.addAll(listaCompleta);
                } else {
                    String filtro = constraint.toString().toLowerCase().trim();
                    for (Products producto : listaCompleta) {
                        if (producto.getName().toLowerCase().contains(filtro)) {
                            listaFiltrada.add(producto);
                        }
                    }
                }

                FilterResults results = new FilterResults();
                results.values = listaFiltrada;
                return results;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                clear();
                addAll((List<Products>) results.values);
                notifyDataSetChanged();
            }
        };
    }
}