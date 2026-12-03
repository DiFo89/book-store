package com.example.bookstore.src.features.review.controller;

import com.example.bookstore.src.features.review.ReviewService;
import com.example.bookstore.src.features.review.dto.AdminCreateReviewDto;
import com.example.bookstore.src.features.review.dto.AdminUpdateReviewDto;
import com.example.bookstore.src.features.review.dto.ResponseReviewDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/admin/reviews")
public class AdminReviewController {
    private final ReviewService reviewService;

    public AdminReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseReviewDto createReviewAdmin(@Valid @RequestBody AdminCreateReviewDto createReviewDto){
        return reviewService.createReviewAdmin(createReviewDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReviewAdmin(@PathVariable long id){
        reviewService.deleteReviewByIdAdmin(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseReviewDto updateReviewAdmin(@Valid @RequestBody AdminUpdateReviewDto updateReviewDto){
        return reviewService.updateReviewAdmin(updateReviewDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE)
    public List<ResponseReviewDto> getReviews(){
        return reviewService.getReviews();
    }
}
