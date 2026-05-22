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

public class Comida extends Fragment {

    private static final String ARG_RESTAURANT = "restaurante";
    private String nombreRestaurante;
    private ListView listView;
    private MenuAdapter adapter;
    private ArrayList<Products> listaProductos;

    public static Comida newInstance(String restaurante) {
        Comida fragment = new Comida();
        Bundle args = new Bundle();
        args.putString(ARG_RESTAURANT, restaurante);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            nombreRestaurante = getArguments().getString(ARG_RESTAURANT);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_comida, container, false);
        listView = view.findViewById(R.id.listViewComida);
        listaProductos = new ArrayList<>();

        // URLs específicas para CADA comida real
        switch (nombreRestaurante) {
            case "Restaurante El Cardenal":
                listaProductos.add(new Products("Quesadillas de Huitlacoche", 280, "Exquisitas quesadillas rellenas de huitlacoche fresco, un hongo cornudo altamente premiado en la gastronomía mexicana. Servidas con crema acida.", "https://images.unsplash.com/photo-1618040996337-56904b7850b9?w=800"));
                listaProductos.add(new Products("Chile en Nogada", 450, "El platillo bandera de México. Un chile poblano relleno de picadillo, bañado en salsa de nuez de castilla y decorado con granada y perejil.", "https://images.unsplash.com/photo-1596797038530-2c107229654b?w=800"));
                listaProductos.add(new Products("Mole de Xiqueñixtle", 380, "Receta ancestral elaborada con chiles secos, tomate, chocolates de Oaxaca y más de 20 ingredientes molidos a mano.", "https://images.unsplash.com/photo-1623428187969-5da2dcea5ebf?w=800"));
                break;
            case "Limosneros":
                listaProductos.add(new Products("Escamoles en Mantequilla", 480, "Conocidos como caviar mexicano. Larvas de hormiga arriera sazonadas con mantequilla, epazote y chile serrano.", "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800"));
                listaProductos.add(new Products("Mixiote de Cordero", 350, "Carne de cordero envuelta en la piel del maguey (mixiote), cocida lentamente al vapor con chiles y especias.", "https://images.unsplash.com/photo-1544025162-d76694265947?w=800"));
                break;
            case "Gardela":
                listaProductos.add(new Products("Pizza Napolitana Margarita", 290, "Masa fermentada 72 horas, salsa San Marzano, mozzarella de búfala y albahaca fresca horneada en horno de leña.", "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=800"));
                listaProductos.add(new Products("Pasta Cacio e Pepe", 320, "Espagueti clásico romano con queso pecorino romano fundido y pimienta negra recién molida.", "https://images.unsplash.com/photo-1473093295043-cdd812d0e601?w=800"));
                break;
            case "ARDA":
                listaProductos.add(new Products("Cochinita Pibil", 280, "Cerdo marinado en achiote y jugo de naranja agria, envuelto en hojas de plátano y cocido por horas bajo tierra.", "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=800"));
                listaProductos.add(new Products("Sopa de Lima", 160, "Caldo de pollo ligero con un toque cítrico inconfundible de la lima yucateca, acompañada de trocitos de pollo y tortilla.", "https://images.unsplash.com/photo-1547592166-23ac45744acd?w=800"));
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