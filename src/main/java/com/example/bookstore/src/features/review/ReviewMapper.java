package com.example.bookstore.src.features.review;

import com.example.bookstore.src.features.book.dto.BookResponseDto;
import com.example.bookstore.src.features.review.dto.*;
import com.example.bookstore.src.features.review.entity.Review;
import com.example.bookstore.src.features.user.dto.UserResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public ReviewMapper(){}
    public Review fromCreateDtoAdmin(AdminCreateReviewDto createReviewDto){
        Review review = new Review();

        review.setBookId(createReviewDto.bookId());
        review.setComment(createReviewDto.comment());
        review.setUserId(createReviewDto.userId());
        review.setTitle(createReviewDto.title());
        review.setRating(createReviewDto.rating());

        return review;
    }
    public Review fromUpdateDtoAdmin(AdminUpdateReviewDto updateReviewDto){
        Review review = new Review();
        review.setId(updateReviewDto.id());
        review.setBookId(updateReviewDto.bookId());
        review.setComment(updateReviewDto.comment());
        review.setUserId(updateReviewDto.userId());
        review.setTitle(updateReviewDto.title());
        review.setRating(updateReviewDto.rating());

        return review;
    }
    public ResponseReviewDto toResponseEntity(Review review, UserResponseDto user, BookResponseDto book){
        return new ResponseReviewDto(review.getId(), review.getTitle(), review.getComment(), user, book, review.getRating(), review.getCreatedAt(), review.getUpdatedAt());
    }
    public Review fromCreateDto(CreateReviewDto createReviewDto, long userId){
        Review review = new Review();

        review.setBookId(createReviewDto.bookId());
        review.setComment(createReviewDto.comment());
        review.setUserId(userId);
        review.setTitle(createReviewDto.title());
        review.setRating(createReviewDto.rating());

        return review;
    }
    public Review fromUpdateDto(UpdateReviewDto updateReviewDto, long userId){
        Review review = new Review();
        review.setId(updateReviewDto.id());
        review.setBookId(updateReviewDto.bookId());
        review.setComment(updateReviewDto.comment());
        review.setUserId(userId);
        review.setTitle(updateReviewDto.title());
        review.setRating(updateReviewDto.rating());

        return review;
    }
}
