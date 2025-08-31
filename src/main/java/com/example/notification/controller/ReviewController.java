package com.example.notification.controller;


import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.response.ReviewResponse;
import com.example.notification.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/person")
    public ResponseEntity<Void> createReviewToPerson(@RequestBody ReviewRequest reviewRequest) {
        reviewService.createReviewToPerson(reviewRequest);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/shop")
    public ResponseEntity<Void> createReviewToShop(@RequestBody ReviewRequest reviewRequest) {
        reviewService.createReviewToShop(reviewRequest);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/shop/{shopId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByShopId(
            @PathVariable Long shopId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsByShopId(shopId, page, size);
        return ResponseEntity.ok(reviews);
    }
    @GetMapping("/person/{personId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByPersonId(
            @PathVariable Long personId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsByPersonId(personId, page, size);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/shops/author/{authorId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsOfShopsByAuthorId(
            @PathVariable Long authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsOfShopsByAuthorId(authorId, page, size);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/review/{reviewId}")
    public ResponseEntity<ReviewResponse> getReviewById(
            @PathVariable Long reviewId) {
        ReviewResponse review = reviewService.getReviewById(reviewId);
        return ResponseEntity.ok(review);
    }

    @GetMapping("/persons/author/{authorId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsOfPersonsByAuthorId(
            @PathVariable Long authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsOfPersonsByAuthorId(authorId, page, size);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping
    public ResponseEntity<List<ReviewResponse>> getAllReviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getAllReviewsPaginated(page, size);
        return ResponseEntity.ok(reviews);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.ok().build();
    }
}