package com.example.restaurantes_cdmx;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.restaurantes_cdmx.fragments.Bebidas;
import com.example.restaurantes_cdmx.fragments.Comida;
import com.example.restaurantes_cdmx.fragments.Complementos;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class RestaurantDetailActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private String nombreRestaurante;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant_detail);

        Toolbar toolbar = findViewById(R.id.toolbarDetail);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);

            String nombreRest = getIntent().getStringExtra("nombreRestaurante");
            if (nombreRest != null) {
                getSupportActionBar().setTitle("Menú: " + nombreRest);
            } else {
                getSupportActionBar().setTitle("Menú del Restaurante");
            }
        }
        nombreRestaurante = getIntent().getStringExtra("nombreRestaurante");

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        ViewPagerAdapter adapter = new ViewPagerAdapter(this, nombreRestaurante);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0: tab.setText("Comida"); break;
                        case 1: tab.setText("Bebidas"); break;
                        case 2: tab.setText("Complementos"); break;
                    }
                }
        ).attach();

        int tab = getIntent().getIntExtra("tab", 0);
        viewPager.setCurrentItem(tab);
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
                Fragment fragment = getSupportFragmentManager().findFragmentByTag("f" + viewPager.getCurrentItem());
                if (fragment instanceof Comida) {
                    ((Comida) fragment).filtrar(newText);
                } else if (fragment instanceof Bebidas) {
                    ((Bebidas) fragment).filtrar(newText);
                } else if (fragment instanceof Complementos) {
                    ((Complementos) fragment).filtrar(newText);
                }
                return true;
            }
        });
        return true;
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}