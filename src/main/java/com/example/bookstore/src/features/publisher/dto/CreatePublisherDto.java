package com.example.bookstore.src.features.publisher.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreatePublisherDto(
    @NotBlank(message = "Name is required")
    @Size(min = 1)
    String name
){}
