package com.example.restaurantes_cdmx.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.restaurantes_cdmx.R;
import com.example.restaurantes_cdmx.model.Products;

import java.util.List;

public class ProductListAdapter extends ArrayAdapter<Products> {

    private Context context;
    private List<Products> productos;

    public ProductListAdapter(Context context, List<Products> productos) {
        super(context, 0, productos);
        this.context = context;
        this.productos = productos;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_product_list, parent, false);
        }

        Products producto = productos.get(position);

        TextView txtNombre = convertView.findViewById(R.id.txtNombreProducto);
        TextView txtPrecio = convertView.findViewById(R.id.txtPrecioProducto);

        txtNombre.setText(producto.getName());
        txtPrecio.setText("$" + producto.getPrice());

        return convertView;
    }
}