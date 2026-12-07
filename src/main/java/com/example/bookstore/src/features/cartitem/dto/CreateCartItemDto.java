package com.example.bookstore.src.features.cartitem.dto;

import jakarta.validation.constraints.NotNull;

public record CreateCartItemDto(
        @NotNull(message = "Book id is required")
        long bookId,
        @NotNull(message = "Quantity is required")
        long quantity
){}
