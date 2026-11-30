package com.example.bookstore.src.features.publisher.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdatePublisherDto(
        long id,
        @NotBlank(message = "First name is required")
        @Size(min = 1)
        String name
){}
