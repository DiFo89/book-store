package com.example.bookstore.src.features.user.dto;

public record UserResponseDto (
        long id,

        String firstName,

        String lastName,

        String secondName,

        String email,

        String login
){}
