package com.example.bookstore.src.features.review.exceptions;

public class ReviewBookNotExists extends RuntimeException {
    public ReviewBookNotExists(long id) {
        super("Book with id " + id + " not exists");
    }
}
