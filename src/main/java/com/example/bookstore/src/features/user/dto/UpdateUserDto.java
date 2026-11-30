package com.example.bookstore.src.features.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserDto (
        @NotBlank(message = "First name is require")
    @Size(max = 100)
    String firstName,

    @NotBlank(message = "Last name is require")
    @Size(max = 100)
    String lastName,

    @NotBlank(message = "Second name is require")
    @Size(max = 100)
    String secondName,

    @Email(message = "Incorrect email")
    String email
){}
