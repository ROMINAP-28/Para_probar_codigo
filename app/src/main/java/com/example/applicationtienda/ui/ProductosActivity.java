package com.example.applicationtienda.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.applicationtienda.R;
import com.example.applicationtienda.domain.model.Product;
import com.example.applicationtienda.infrastructure.persistence.RoomProductRepository;
import com.example.applicationtienda.patterns.creational.CartManager;

import java.util.List;

public class ProductosActivity extends AppCompatActivity {

    private RecyclerView rvProductos;
    private RoomProductRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_productos);

        // RecyclerView
        rvProductos = findViewById(R.id.rvProductos);
        rvProductos.setLayoutManager(new LinearLayoutManager(this));

        // Repositorio
        repository = new RoomProductRepository(this);

        // Cargar productos desde Room
        new Thread(() -> {

            // Si la base está vacía, insertar productos de prueba
            if (repository.isEmpty()) {
                repository.addSampleProducts();
            }

            List<Product> productos = repository.getAllProducts();

            runOnUiThread(() -> {

                ProductoReciclerAdapter adapter =
                        new ProductoReciclerAdapter(productos, producto -> {

                            CartManager.getInstance().agregarProducto(producto);

                            Toast.makeText(
                                    ProductosActivity.this,
                                    producto.getName() + " agregado al carrito",
                                    Toast.LENGTH_SHORT
                            ).show();

                        });

                rvProductos.setAdapter(adapter);

            });

        }).start();

        // Botones de navegación
        Button btnInicio = findViewById(R.id.btnInicio);
        Button btnCuenta = findViewById(R.id.btnCuenta);
        Button btnCarrito = findViewById(R.id.btnCarrito);

        btnInicio.setOnClickListener(v -> {
            // Ya estamos en Inicio
        });

        btnCuenta.setOnClickListener(v ->
                startActivity(new Intent(this, CuentaActivity.class)));

        btnCarrito.setOnClickListener(v ->
                startActivity(new Intent(this, CarritoActivity.class)));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}