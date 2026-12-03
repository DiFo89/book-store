package com.example.bookstore.src.features.review;

import com.example.bookstore.src.features.book.BookService;
import com.example.bookstore.src.features.review.dto.*;
import com.example.bookstore.src.features.review.entity.Review;
import com.example.bookstore.src.features.review.exceptions.ReviewAlreadyExistsUserId;
import com.example.bookstore.src.features.review.exceptions.ReviewBookNotExists;
import com.example.bookstore.src.features.review.exceptions.ReviewIncorrectUserId;
import com.example.bookstore.src.features.review.exceptions.ReviewNotFoundException;
import com.example.bookstore.src.features.user.entity.User;
import com.example.bookstore.src.features.user.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {
    final ReviewRepository reviewRepository;
    final ReviewMapper reviewMapper;
    final BookService bookService;
    final UserService userService;

    ReviewService(ReviewRepository reviewRepository, ReviewMapper reviewMapper, BookService bookService, UserService userService){
        this.reviewRepository = reviewRepository;
        this.reviewMapper = reviewMapper;
        this.userService = userService;
        this.bookService = bookService;
    }

    @Transactional
    public ResponseReviewDto createReviewAdmin(AdminCreateReviewDto createReviewDto){
        Review review = reviewRepository.save(reviewMapper.fromCreateDtoAdmin(createReviewDto));
        return reviewMapper.toResponseEntity(review, userService.getUserById(createReviewDto.userId()), bookService.getBookById(createReviewDto.bookId()));
    }

    public void deleteReviewByIdAdmin(long id){
        Review user = getReviewEntityById(id);
        reviewRepository.delete(user);
    }
    public ResponseReviewDto updateReviewAdmin(AdminUpdateReviewDto updateReviewDto){
        getReviewEntityById(updateReviewDto.id());
        Review updatedReview = reviewMapper.fromUpdateDtoAdmin(updateReviewDto);
        final Review updateResult = reviewRepository.save(updatedReview);
        return reviewMapper.toResponseEntity(updateResult,userService.getUserById(updateReviewDto.userId()), bookService.getBookById(updateReviewDto.bookId()));
    }
    public ResponseReviewDto getReviewById(long id){
        Review review = getReviewEntityById(id);
        return reviewMapper.toResponseEntity(review, userService.getUserById(review.getUserId()), bookService.getBookById(review.getBookId()));
    }
    public List<ResponseReviewDto> getReviews(){
        List<Review> reviews = reviewRepository.findAll();
        return reviews.stream().map((el )->reviewMapper.toResponseEntity(el, userService.getUserById(el.getUserId()), bookService.getBookById(el.getBookId()))).toList();
    }
    public Review getReviewEntityById(long reviewId){
        return reviewRepository.findById(reviewId).orElseThrow(()->new ReviewNotFoundException(reviewId));
    }

    @Transactional
    public ResponseReviewDto createReview(CreateReviewDto createReviewDto, String login){
        User user = userService.getByLogin(login);
        if(reviewRepository.existsReviewByUserId(user.getId())){
            throw new ReviewAlreadyExistsUserId(user.getId());
        }
        if(bookService.notExistsById(createReviewDto.bookId())){
            throw new ReviewBookNotExists(createReviewDto.bookId());
        }
        Review review = reviewRepository.save(reviewMapper.fromCreateDto(createReviewDto, user.getId()));
        return reviewMapper.toResponseEntity(review, userService.getUserById(review.getUserId()), bookService.getBookById(review.getBookId()));
    }

    public ResponseReviewDto updateReview(UpdateReviewDto updateReviewDto, String login){
        User user = userService.getByLogin(login);
        if(bookService.notExistsById(updateReviewDto.bookId())){
            throw new ReviewBookNotExists(updateReviewDto.bookId());
        }
        Review review = reviewRepository.save(reviewMapper.fromUpdateDto(updateReviewDto, user.getId()));
        return reviewMapper.toResponseEntity(review, userService.getUserById(review.getUserId()), bookService.getBookById(review.getBookId()));
    }

    public void deleteReviewById(long id, String login){
        User user = userService.getByLogin(login);
        Review review = getReviewEntityById(id);
        if(review.getUserId() != user.getId()){
            throw new ReviewIncorrectUserId(user.getId());
        }
        reviewRepository.delete(review);
    }

    public List<ResponseReviewDto> getReviewsByUserLogin(String login){
        User user = userService.getByLogin(login);
        List<Review> reviews = reviewRepository.findByUserId(user.getId());
        return reviews.stream().map((el )->reviewMapper.toResponseEntity(el, userService.getUserById(el.getUserId()), bookService.getBookById(el.getBookId()))).toList();
    }

    public List<ResponseReviewDto> getReviewsByBookId(long bookId){
        List<Review> reviews = reviewRepository.findByBookId(bookId);
        return reviews.stream().map((el )->reviewMapper.toResponseEntity(el, userService.getUserById(el.getUserId()), bookService.getBookById(el.getBookId()))).toList();
    }
    public Optional<ResponseReviewDto> getReviewsByBookIdAndLogin(long bookId, String login){
        User user = userService.getByLogin(login);
        return reviewRepository.findByUserIdAndBookId(user.getId(), bookId)
                .map(review -> reviewMapper.toResponseEntity(
                        review,
                        userService.getUserById(review.getUserId()),
                        bookService.getBookById(review.getBookId())
                ));
    }




}
