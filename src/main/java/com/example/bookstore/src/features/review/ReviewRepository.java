package com.example.bookstore.src.features.review;

import com.example.bookstore.src.features.review.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    boolean existsReviewByUserId(long userId);
    List<Review> findByUserId(long userId);
    List<Review> findByBookId(long bookId);
    Optional<Review> findByUserIdAndBookId(long userId, long bookId);
}
