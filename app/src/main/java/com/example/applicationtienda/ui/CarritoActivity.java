package com.example.applicationtienda.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.applicationtienda.R;
import com.example.applicationtienda.domain.model.Cart;
import com.example.applicationtienda.patterns.creational.CartManager;

public class CarritoActivity extends AppCompatActivity {

    private RecyclerView rvCarrito;
    private TextView tvTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_carrito);

        rvCarrito = findViewById(R.id.rvCarrito);
        tvTotal = findViewById(R.id.tvTotal);

        rvCarrito.setLayoutManager(new LinearLayoutManager(this));

        Cart carrito = CartManager.getInstance().getCart();

        CarritoRecyclerAdapter adapter =
                new CarritoRecyclerAdapter(carrito.getItems());

        rvCarrito.setAdapter(adapter);

        tvTotal.setText("Total: S/. " + carrito.getTotal());

        // Botones de navegación
       /* Button btnInicio = findViewById(R.id.btnInicio);
        Button btnCuenta = findViewById(R.id.btnCuenta);
        Button btnCarrito = findViewById(R.id.btnCarrito);
        Button btnComprar = findViewById(R.id.btnComprar); // ← NUEVO

        btnInicio.setOnClickListener(v ->
                startActivity(new Intent(this, ProductosActivity.class)));

        btnCuenta.setOnClickListener(v ->
                startActivity(new Intent(this, CuentaActivity.class)));

        btnCarrito.setOnClickListener(v -> {
            // Ya estamos aquí
        });*/
        Button btnComprar = findViewById(R.id.btnComprar);

        btnComprar.setOnClickListener(v -> {
            if (carrito.getItems().isEmpty()) {
                android.widget.Toast.makeText(this,
                        "Tu carrito está vacío",
                        android.widget.Toast.LENGTH_SHORT).show();
            } else {
                startActivity(new Intent(this, CheckoutActivity.class));
            }
        });

        // ← NUEVO: Ir a Checkout
        btnComprar.setOnClickListener(v -> {
            if (carrito.getItems().isEmpty()) {
                android.widget.Toast.makeText(this, "Tu carrito está vacío",
                        android.widget.Toast.LENGTH_SHORT).show();
            } else {
                startActivity(new Intent(this, CheckoutActivity.class));
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}