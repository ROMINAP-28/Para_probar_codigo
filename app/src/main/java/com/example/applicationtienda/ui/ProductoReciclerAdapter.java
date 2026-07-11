package com.example.applicationtienda.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.applicationtienda.R;
import com.example.applicationtienda.domain.model.Product;

import java.util.List;

public class ProductoReciclerAdapter extends RecyclerView.Adapter<ProductoReciclerAdapter.ProductoViewHolder> {

    private List<Product> productos;
    private OnAgregarClickListener listener;

    // Constructor
    public ProductoReciclerAdapter(List<Product> productos, OnAgregarClickListener listener) {
        this.productos = productos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto, parent, false);

        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {

        Product producto = productos.get(position);

        holder.tvNombre.setText(producto.getName());
        holder.tvCategoria.setText(producto.getCategory());
        holder.tvPrecio.setText("S/. " + producto.getPrice());

        holder.btnAgregar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAgregar(producto);
            }
        });
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    // Interfaz para detectar el clic en Agregar
    public interface OnAgregarClickListener {
        void onAgregar(Product producto);
    }

    static class ProductoViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombre;
        TextView tvCategoria;
        TextView tvPrecio;
        Button btnAgregar;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            btnAgregar = itemView.findViewById(R.id.btnAgregar);
        }
    }
}