package com.example.restaurantes_cdmx.fragments;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.example.restaurantes_cdmx.FoodDetailActivity;
import com.example.restaurantes_cdmx.R;
import com.example.restaurantes_cdmx.adapter.MenuAdapter;
import com.example.restaurantes_cdmx.model.Products;
import java.util.ArrayList;

public class Bebidas extends Fragment {
    private static final String ARG_RESTAURANT = "restaurante";
    private String nombreRestaurante;
    private ListView listView;
    private MenuAdapter adapter;
    private ArrayList<Products> listaProductos;

    public static Bebidas newInstance(String restaurante) {
        Bebidas fragment = new Bebidas();
        Bundle args = new Bundle();
        args.putString(ARG_RESTAURANT, restaurante);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) nombreRestaurante = getArguments().getString(ARG_RESTAURANT);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bebidas, container, false);
        listView = view.findViewById(R.id.listViewBebidas);
        listaProductos = new ArrayList<>();

        switch (nombreRestaurante) {
            case "Restaurante El Cardenal":
                listaProductos.add(new Products("Aguamiel Fresca", 120, "Savia dulce extraída directamente del maguey, servida fría. Una bebida ancestral y refrescante.", "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=800"));
                listaProductos.add(new Products("Chocolate de Agua", 110, "Receta prehispánica de chocolate caliente preparado con agua, cacao de origen y canela.", "https://images.unsplash.com/photo-1542990253-0d0f5be5f0ed?w=800"));
                break;
            case "Limosneros":
                listaProductos.add(new Products("Mezcal Artesanal", 250, "Mezcal de pechuga de maguey, producido en Oaxaca. Notas ahumadas intensas y un final suave.", "https://images.unsplash.com/photo-1551024709-8f23befc6f87?w=800"));
                listaProductos.add(new Products("Pulque Curado de Fresa", 110, "Bebida fermentada del maguey curada con fresas frescas de temporada.", "https://images.unsplash.com/photo-1536935338788-846bb9981813?w=800"));
                break;
            case "Gardela":
                listaProductos.add(new Products("Vino Chianti Clásico", 380, "Vino tinto italiano seco con aromas a cerezas rojas y violetas, perfecto para maridar pastas.", "https://images.unsplash.com/photo-1510812431401-41d2bd2722f3?w=800"));
                listaProductos.add(new Products("Limonada de Hierbas", 100, "Limonada natural infusionada con albahaca fresca y un toque de jengibre.", "https://images.unsplash.com/photo-1621263764928-df1444c5e859?w=800"));
                break;
            case "ARDA":
                listaProductos.add(new Products("Cerveza Yucateca", 110, "Cerveza artesanal local estilo lager, ligera y refrescante ideal para el clima cálido.", "https://images.unsplash.com/photo-1608270586620-248524c67de9?w=800"));
                listaProductos.add(new Products("Xtabentún", 130, "Licor dulce y anisado tradicional de Yucatán, elaborado con miel de abeja y flor de xtabentún.", "https://images.unsplash.com/photo-1558642452-9d2a7deb7f62?w=800"));
                break;
        }

        adapter = new MenuAdapter(requireContext(), listaProductos);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view1, position, id) -> {
            Products p = listaProductos.get(position);
            Intent intent = new Intent(getActivity(), FoodDetailActivity.class);
            intent.putExtra("nombre", p.getName());
            intent.putExtra("precio", "$" + p.getPrice());
            intent.putExtra("descripcion", p.getDescription());
            intent.putExtra("urlImagen", p.getImageUrl());
            startActivity(intent);
        });

        return view;
    }

    public void filtrar(String texto) {
        if (adapter != null) {
            adapter.getFilter().filter(texto);
        }
    }
}