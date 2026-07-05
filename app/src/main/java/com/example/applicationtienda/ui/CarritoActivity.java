package com.example.applicationtienda.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.applicationtienda.R;
import com.example.applicationtienda.ui.theme.CuentaActivity;

public class CarritoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_carrito);
        Button btnInicio = findViewById(R.id.btnInicio);
        Button btnCuenta = findViewById(R.id.btnCuenta);
        Button btnCarrito = findViewById(R.id.btnCarrito);

        btnInicio.setOnClickListener(v -> {
            Intent intent = new Intent(CarritoActivity.this, ProductosActivity.class);
            startActivity(intent);
        });

        btnCuenta.setOnClickListener(v -> {
            Intent intent = new Intent(CarritoActivity.this, CuentaActivity.class);
            startActivity(intent);
        });

        btnCarrito.setOnClickListener(v -> {
            // Ya estamos en Carrito
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}