package com.example.applicationtienda.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.applicationtienda.infrastructure.persistence.AppDatabase;
import com.example.applicationtienda.infrastructure.persistence.RoomOrderRepository;
import com.example.applicationtienda.R;
import com.example.applicationtienda.domain.model.Cart;
import com.example.applicationtienda.patterns.creational.CartManager;

public class CheckoutActivity extends AppCompatActivity {

    private LinearLayout opcionEfectivo, opcionTarjeta, opcionYape;
    private String metodoPagoSeleccionado = "Efectivo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_checkout);

        // Referencias a las opciones de pago
        opcionEfectivo = findViewById(R.id.opcionEfectivo);
        opcionTarjeta = findViewById(R.id.opcionTarjeta);
        opcionYape = findViewById(R.id.opcionYape);
        Button btnFinalizar = findViewById(R.id.btnFinalizarCompra);

        // Listeners para métodos de pago
        opcionEfectivo.setOnClickListener(v -> seleccionarMetodo("Efectivo"));
        opcionTarjeta.setOnClickListener(v -> seleccionarMetodo("Tarjeta"));
        opcionYape.setOnClickListener(v -> seleccionarMetodo("Yape"));

        // Botón finalizar compra
        btnFinalizar.setOnClickListener(v -> {

            Cart carrito = CartManager.getInstance().getCart();

            if (carrito.getItems().isEmpty()) {
                Toast.makeText(this, "Tu carrito está vacío", Toast.LENGTH_SHORT).show();
                return;
            }

            new Thread(() -> {

                AppDatabase db = AppDatabase.getInstance(this);

                RoomOrderRepository repository =
                        new RoomOrderRepository(db);

                repository.guardarPedido(
                        "USER_001",
                        metodoPagoSeleccionado,
                        carrito.getItems(),
                        carrito.getTotal()
                );

                runOnUiThread(() -> {

                    Toast.makeText(
                            this,
                            "Compra realizada correctamente.\nMétodo de pago: " + metodoPagoSeleccionado,
                            Toast.LENGTH_LONG
                    ).show();

                    carrito.clear();

                    Intent intent = new Intent(this, MisComprasActivity.class);
                    intent.putExtra("COMPRA_REALIZADA", true);
                    startActivity(intent);

                    finish();

                });

            }).start();

        });

        // ← ESTA ES LA LÍNEA CORREGIDA (sin comentario en medio)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void seleccionarMetodo(String metodo) {
        metodoPagoSeleccionado = metodo;

        // Resetear todos los fondos
        opcionEfectivo.setBackgroundResource(R.drawable.bg_metodo_pago_unselected);
        opcionTarjeta.setBackgroundResource(R.drawable.bg_metodo_pago_unselected);
        opcionYape.setBackgroundResource(R.drawable.bg_metodo_pago_unselected);

        // Resaltar el seleccionado
        switch (metodo) {
            case "Efectivo":
                opcionEfectivo.setBackgroundResource(R.drawable.bg_metodo_pago_selected);
                break;
            case "Tarjeta":
                opcionTarjeta.setBackgroundResource(R.drawable.bg_metodo_pago_selected);
                break;
            case "Yape":
                opcionYape.setBackgroundResource(R.drawable.bg_metodo_pago_selected);
                break;
        }
    }
}