package com.example.bookstore.src.features.review.controller;

import com.example.bookstore.src.features.authorization.entity.UserPrincipal;
import com.example.bookstore.src.features.review.ReviewService;
import com.example.bookstore.src.features.review.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseReviewDto getReviewById(@PathVariable long id){
        return reviewService.getReviewById(id);
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseReviewDto createReview(@Valid @RequestBody CreateReviewDto createReviewDto, @AuthenticationPrincipal UserPrincipal principal){
        return reviewService.createReview(createReviewDto, principal.getUsername());
    }

    @DeleteMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(@PathVariable long id, @AuthenticationPrincipal UserPrincipal principal){
        reviewService.deleteReviewById(id, principal.getUsername());
    }

    @PatchMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseReviewDto updateReview(@Valid @RequestBody UpdateReviewDto updateReviewDto, @AuthenticationPrincipal UserPrincipal principal){
        return reviewService.updateReview(updateReviewDto, principal.getUsername());
    }

    //Отзывы текущего пользователя
    @GetMapping(value = "/user", consumes = MediaType.APPLICATION_JSON_VALUE)
    public List<ResponseReviewDto> getUserReviews(@AuthenticationPrincipal UserPrincipal principal){
        return reviewService.getReviewsByUserLogin(principal.getUsername());
    }

    //Отзывы на книгу
    @GetMapping(value = "/by-book", consumes = MediaType.APPLICATION_JSON_VALUE)
    public List<ResponseReviewDto> getReviewsByBook(@Valid @RequestParam long bookId){
        return reviewService.getReviewsByBookId(bookId);
    }
    //Отзыв текущего пользователя на книгу
    @GetMapping(value = "/by-book-user", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Optional<ResponseReviewDto> getReviewsByBookAndUser(@Valid @RequestParam long bookId, @AuthenticationPrincipal UserPrincipal principal){
        return reviewService.getReviewsByBookIdAndLogin(bookId, principal.getUsername());
    }
}
