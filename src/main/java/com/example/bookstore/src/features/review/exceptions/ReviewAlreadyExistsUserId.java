package com.example.bookstore.src.features.review.exceptions;

public class ReviewAlreadyExistsUserId extends RuntimeException {
    public ReviewAlreadyExistsUserId(long userId) {
        super("Review with userId " + userId + " already exists");
    }
}
