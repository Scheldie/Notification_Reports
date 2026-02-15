package com.example.notification.controller;


import com.example.notification.dto.response.ReviewResponse;
import com.example.notification.security.AuthenticatedUser;
import com.example.notification.security.CurrentUser;
import com.example.notification.security.ResourceType;
import com.example.notification.security.VerifyOwnership;
import com.example.notification.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/avg/person/{personId}")
    public ResponseEntity<Map<String, Object>> getAvgReviewsByPersonId(
            @PathVariable UUID personId) {
        Map<String, Object> rate = reviewService.getRateByPersonId(personId);
        return ResponseEntity.ok(rate);
    }

    @GetMapping("/person/{personId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByPersonId(
            @PathVariable UUID personId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsByPersonId(personId, page, size);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/persons/author/{authorId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByAuthorId(
            @PathVariable UUID authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReviewResponse> reviews = reviewService.getReviewsByAuthorId(authorId, page, size);
        return ResponseEntity.ok(reviews);
    }

    @VerifyOwnership(ResourceType.REVIEW)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(
            @CurrentUser AuthenticatedUser user,
            @PathVariable UUID id) {
        log.debug("user {} deleting own review {}", user.userId(), id);
        reviewService.deleteReview(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/exists/{reviewId}")
    public ResponseEntity<Boolean> reviewExistsById(@PathVariable UUID reviewId) {
        boolean exists = reviewService.existsById(reviewId);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/{reviewId}/author")
    public ResponseEntity<UUID> getReviewAuthorId(@PathVariable UUID reviewId) {
        UUID authorId = reviewService.getAuthorById(reviewId);
        if (authorId == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(authorId);
    }

    @GetMapping("/person/{personId}/author/{authorId}")
    public Boolean hasReviewsByAuthorId(
            @PathVariable UUID personId,
            @PathVariable UUID authorId
            ) {
        return reviewService.hasReviewsByAuthorId(personId, authorId);
    }

    @GetMapping("/review/{reviewId}")
    public ResponseEntity<ReviewResponse> getReviewById(@PathVariable UUID reviewId) {
        ReviewResponse review = reviewService.getReviewById(reviewId);
        return ResponseEntity.ok(review);
    }
}