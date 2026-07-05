package com.example.applicationtienda.ui.theme;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.applicationtienda.R;
import com.example.applicationtienda.ui.CarritoActivity;
import com.example.applicationtienda.ui.ProductosActivity;

public class CuentaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cuenta);
        Button btnInicio = findViewById(R.id.btnInicio);
        Button btnCuenta = findViewById(R.id.btnCuenta);
        Button btnCarrito = findViewById(R.id.btnCarrito);

        btnInicio.setOnClickListener(v -> {
            Intent intent = new Intent(CuentaActivity.this, ProductosActivity.class);
            startActivity(intent);
        });

        btnCarrito.setOnClickListener(v -> {
            Intent intent = new Intent(CuentaActivity.this, CarritoActivity.class);
            startActivity(intent);
        });

        btnCuenta.setOnClickListener(v -> {
            // Ya estamos en Cuenta
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}