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

public class Complementos extends Fragment {
    private static final String ARG_RESTAURANT = "restaurante";
    private String nombreRestaurante;
    private ListView listView;
    private MenuAdapter adapter;
    private ArrayList<Products> listaProductos;

    public static Complementos newInstance(String restaurante) {
        Complementos fragment = new Complementos();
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
        View view = inflater.inflate(R.layout.fragment_complementos, container, false);
        listView = view.findViewById(R.id.listViewComplementos);
        listaProductos = new ArrayList<>();

        switch (nombreRestaurante) {
            case "Restaurante El Cardenal":
                listaProductos.add(new Products("Guacamole de Huitlacoche", 220, "Cremosa mezcla de aguacate con huitlacoche, servida con totopos calientes de maíz azul.", "https://images.unsplash.com/photo-1600891964092-4316c288032e?w=800"));
                listaProductos.add(new Products("Pan Dulce de Horno", 90, "Selección de panes dulces tradicionales horneados con leña cada mañana.", "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=800"));
                break;
            case "Limosneros":
                listaProductos.add(new Products("Chicharrón de Harina", 80, "Crujientes chicharrones de harina de maíz sazonados con chile en polvo y limón.", "https://images.unsplash.com/photo-1585032226651-759b368d7246?w=800"));
                listaProductos.add(new Products("Salsa de Molcajete", 70, "Salsa picante preparada al momento en molcajete de piedra volcánica con tomate, chile y cilantro.", "https://images.unsplash.com/photo-1563379926898-05f4575a45d8?w=800"));
                break;
            case "Gardela":
                listaProductos.add(new Products("Pan de Masa Madre", 100, "Pan artesanal fermentado por 48 horas, corteza crujiente y miga esponjosa.", "https://images.unsplash.com/photo-1585478259715-876acc5be8eb?w=800"));
                listaProductos.add(new Products("Aceite de Oliva y Ajo", 130, "Acompañamiento perfecto: aceite de oliva extravirgen infusionado con ajo asado y especias.", "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=800"));
                break;
            case "ARDA":
                listaProductos.add(new Products("Chiles Habaneros", 40, "Habaneros frescos cortados en rodajas, ideales para agregar un toque picante extremo.", "https://images.unsplash.com/photo-1583119022894-919a68a3d0e3?w=800"));
                listaProductos.add(new Products("Cebolla Morada Encurtida", 45, "Cebolla morada marinada en vinagre de manzana con especias yucatecas.", "https://images.unsplash.com/photo-1567188040759-fb8a883dc6d8?w=800"));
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