package com.example.bookstore.src.features.book.controller;

import com.example.bookstore.src.features.book.BookService;
import com.example.bookstore.src.features.book.dto.BookResponseDto;
import com.example.bookstore.src.features.book.dto.CreateBookDto;
import com.example.bookstore.src.features.book.dto.UpdateBookDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public BookResponseDto getBookById(@PathVariable long id){
        return bookService.getBookById(id);
    }

}
