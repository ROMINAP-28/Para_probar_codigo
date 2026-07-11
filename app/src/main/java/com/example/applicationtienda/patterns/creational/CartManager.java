package com.example.applicationtienda.patterns.creational;

import com.example.applicationtienda.domain.model.Cart;
import com.example.applicationtienda.domain.model.Product;

public class CartManager {

    private static CartManager instance;
    private final Cart cart;

    private CartManager() {
        cart = new Cart("CART001");
    }

    public static CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public Cart getCart() {
        return cart;
    }

    public void agregarProducto(Product producto) {
        cart.addItem(producto, 1);
    }
}