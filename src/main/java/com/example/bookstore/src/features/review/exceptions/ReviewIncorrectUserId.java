package com.example.bookstore.src.features.review.exceptions;

public class ReviewIncorrectUserId extends RuntimeException {
    public ReviewIncorrectUserId(long reviewId) {
        super("Review with id " + reviewId + " not match userId");
    }
}
