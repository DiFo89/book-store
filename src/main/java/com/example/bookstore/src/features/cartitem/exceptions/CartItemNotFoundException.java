package com.example.bookstore.src.features.cartitem.exceptions;

public class CartItemNotFoundException extends RuntimeException {
    public CartItemNotFoundException(Long id) {
        super("Cart item with id " + id + " not found");
    }
}
