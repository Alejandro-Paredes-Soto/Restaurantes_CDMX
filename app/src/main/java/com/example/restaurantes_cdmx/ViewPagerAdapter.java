package com.example.restaurantes_cdmx;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.restaurantes_cdmx.fragments.Bebidas;
import com.example.restaurantes_cdmx.fragments.Comida;
import com.example.restaurantes_cdmx.fragments.Complementos;

public class ViewPagerAdapter extends FragmentStateAdapter {

    private String nombreRestaurante;

    public ViewPagerAdapter(FragmentActivity fa, String nombreRestaurante) {
        super(fa);
        this.nombreRestaurante = nombreRestaurante;
    }

    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return Comida.newInstance(nombreRestaurante);
            case 1: return Bebidas.newInstance(nombreRestaurante);
            default: return Complementos.newInstance(nombreRestaurante);
        }
    }

    @Override
    public int getItemCount() { return 3; }
}