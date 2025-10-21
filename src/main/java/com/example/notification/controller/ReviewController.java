package com.example.notification.controller;


import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.response.ReviewResponse;
import com.example.notification.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    @GetMapping("/avg/person/{personId}")
    public ResponseEntity<Map<String, Object>> getAvgReviewsByPersonId(
            @PathVariable Long personId) {
        Map<String, Object> rate = reviewService.getRateByPersonId(personId);
        return ResponseEntity.ok(rate);
    }

    @GetMapping("/person/{personId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByPersonId(
            @PathVariable Long personId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsByPersonId(personId, page, size);
        return ResponseEntity.ok(reviews);
    }


    @GetMapping("/review/{reviewId}")
    public ResponseEntity<ReviewResponse> getReviewById(
            @PathVariable Long reviewId) {
        ReviewResponse review = reviewService.getReviewById(reviewId);
        return ResponseEntity.ok(review);
    }

    @GetMapping("/persons/author/{authorId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByAuthorId(
            @PathVariable Long authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsByAuthorId(authorId, page, size);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/person/{personId}/author/{authorId}")
    public Boolean hasReviewsByAuthorId(
            @PathVariable Long personId,
            @PathVariable Long authorId
            ) {
        return reviewService.hasReviewsByAuthorId(personId, authorId);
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