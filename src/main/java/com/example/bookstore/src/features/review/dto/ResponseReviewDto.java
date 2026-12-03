package com.example.bookstore.src.features.review.dto;

import com.example.bookstore.src.features.book.dto.BookResponseDto;
import com.example.bookstore.src.features.user.dto.UserResponseDto;

import java.time.Instant;

public record ResponseReviewDto(
    long id,

    String title,

    String comment,

    UserResponseDto user,

    BookResponseDto book,

    Integer rating,

    Instant createdAt,

    Instant updatedAt
){}
