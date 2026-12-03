package com.example.bookstore.src.features.review.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateReviewDto(
        @NotNull(message = "Id is required")
        long id,

        @NotBlank(message = "Title name is required")
        @Size(min = 1)
        String title,

        @NotBlank(message = "Comment is required")
        @Size(min = 1)
        String comment,

        @NotNull(message = "BookId is required")
        long bookId,

        @NotNull(message = "Rating is required")
        Integer rating
) {
}
