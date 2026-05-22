package com.example.restaurantes_cdmx;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.restaurantes_cdmx.adapter.RestaurantAdapter;
import com.example.restaurantes_cdmx.model.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerRestaurants;
    RestaurantAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("Restaurantes CDMX");

        recyclerRestaurants = findViewById(R.id.recyclerRestaurants);

        List<Restaurant> lista = new ArrayList<>();
        lista.add(new Restaurant("Restaurante El Cardenal", "Av. Ayuntamiento 7, Centro", true));
        lista.add(new Restaurant("Limosneros", "Isabel la Católica 30, Centro", true));
        lista.add(new Restaurant("Gardela", "Donceles 96, Centro", true));
        lista.add(new Restaurant("ARDA", "República de Cuba 11, Centro", true));

        recyclerRestaurants.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RestaurantAdapter(lista);
        recyclerRestaurants.setAdapter(adapter);

        adapter.setOnItemClickListener((position, restaurant) -> {
            Intent intent = new Intent(MainActivity.this, RestaurantDetailActivity.class);
            intent.putExtra("nombreRestaurante", restaurant.getName());
            intent.putExtra("tab", 0);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.search_q, menu);
        MenuItem item = menu.findItem(R.id.search);

        androidx.appcompat.widget.SearchView searchView = (androidx.appcompat.widget.SearchView) item.getActionView();

        searchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return false;
            }
        });
        return true;
    }
}