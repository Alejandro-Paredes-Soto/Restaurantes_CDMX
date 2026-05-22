package com.example.restaurantes_cdmx;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;

public class FoodDetailActivity extends AppCompatActivity {

    TextView tvName, tvPrice, tvDescription;
    ImageView ivImagen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_detail);

        Toolbar toolbar = findViewById(R.id.toolbarDetailFood);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);

            String nombreProducto = getIntent().getStringExtra("nombre");
            if (nombreProducto != null) {
                getSupportActionBar().setTitle(nombreProducto);
            } else {
                getSupportActionBar().setTitle("Detalle del Producto");
            }
        }


        tvName = findViewById(R.id.tvName);
        tvName = findViewById(R.id.tvName);
        tvPrice = findViewById(R.id.tvPrice);
        tvDescription = findViewById(R.id.tvDescripcion);
        ivImagen = findViewById(R.id.ivImagenProducto);

        String nombre = getIntent().getStringExtra("nombre");
        String precio = getIntent().getStringExtra("precio");
        String descripcion = getIntent().getStringExtra("descripcion");
        String urlImagen = getIntent().getStringExtra("urlImagen");


        tvName.setText(nombre);
        tvPrice.setText(precio);
        tvDescription.setText(descripcion);

        if (urlImagen != null && !urlImagen.isEmpty()) {
            Glide.with(this)
                    .load(urlImagen)
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .into(ivImagen);
        } else {
            ivImagen.setImageResource(R.drawable.ic_launcher_foreground
            );
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}