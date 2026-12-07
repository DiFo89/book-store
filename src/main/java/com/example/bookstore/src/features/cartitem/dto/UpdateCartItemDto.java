package com.example.bookstore.src.features.cartitem.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateCartItemDto(
        @NotNull
        long id,
        @NotNull
        long bookId,
        @NotNull
        long quantity
){}
