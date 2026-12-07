package com.example.bookstore.src.features.cartitem.dto;

import com.example.bookstore.src.features.book.entity.Book;

public record ResponseCartItemDto(
        long id,
        Book book,
        long quantity
){}
