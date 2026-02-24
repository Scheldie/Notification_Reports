package com.example.notification.serviceImpl;

import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.response.ReviewResponse;
import com.example.notification.entity.Review;
import com.example.notification.exception.ReviewNotFoundException;
import com.example.notification.repository.ReviewRepository;
import com.example.notification.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repository;

    @Override
    public ReviewResponse createReviewToPerson(ReviewRequest reviewRequest) {
        log.info("creating review to person: personId={}, authorId={}", reviewRequest.getPersonId(), reviewRequest.getAuthorId());

        // Check for existing review first (idempotency)
        boolean exists = repository.existsByAuthorIdAndPersonId(
            reviewRequest.getAuthorId(),
            reviewRequest.getPersonId()
        );
        
        if (exists) {
            log.warn("Duplicate review attempt detected and ignored: authorId={}, personId={}",
                reviewRequest.getAuthorId(), reviewRequest.getPersonId());
            // Return existing review instead of creating new one
            Review existingReview = repository.findByAuthorIdAndPersonId(
                reviewRequest.getAuthorId(),
                reviewRequest.getPersonId()
            ).orElseThrow();
            return ReviewResponse.fromEntityToDto(existingReview);
        }

        try {
            Review review = new Review();
            review.setAuthorId(reviewRequest.getAuthorId());
            review.setComment(reviewRequest.getComment());
            review.setRating(reviewRequest.getRating());
            review.setPersonId(reviewRequest.getPersonId());
            review.setCreatedAt(Instant.now());

            review = repository.saveAndFlush(review);
            log.info("Review created successfully: id={}, authorId={}, personId={}",
                review.getId(), review.getAuthorId(), review.getPersonId());
            return ReviewResponse.fromEntityToDto(review);
        } catch (DataIntegrityViolationException e) {
            // Handle race condition - review was created between check and save
            log.warn("Review already exists (race condition handled): authorId={}, personId={}",
                reviewRequest.getAuthorId(), reviewRequest.getPersonId(), e);
            Review existingReview = repository.findByAuthorIdAndPersonId(
                reviewRequest.getAuthorId(),
                reviewRequest.getPersonId()
            ).orElseThrow();
            return ReviewResponse.fromEntityToDto(existingReview);
        }
    }


    @Override
    public List<ReviewResponse> getReviewsByPersonId(UUID id, int page, int size) {
        log.info("getting reviews for personId: {}", id);
        List<ReviewResponse> reviews = repository.findByPersonId(id, PageRequest.of(page, size)).getContent().stream()
                .map(ReviewResponse::fromEntityToDto)
                .toList();
        if (reviews.isEmpty()) {
            log.warn("no reviews found for personId: {}", id);
        }
        return reviews;
    }

    @Override
    public Map<String, Object> getRateByPersonId(UUID id) {
        log.info("getting reviews for personId: {}", id);

        List<ReviewResponse> reviews = repository.getReviewsByPersonId(id).stream()
                .map(ReviewResponse::fromEntityToDto)
                .toList();

        double averageRating = reviews.stream()
                .mapToDouble(ReviewResponse::getRating)
                .average()
                .orElse(0.0);

        int totalRatings = reviews.size();

        Map<String, Object> result = new HashMap<>();
        result.put("averageRating", averageRating);
        result.put("totalRatings", totalRatings);

        return result;
    }

    @Override
    public List<ReviewResponse> getReviewsByAuthorId(UUID authorId, int page, int size) {
        log.info("getting PERSON reviews for authorId: {}", authorId);

        List<ReviewResponse> reviews = repository.findByAuthorIdAndPersonIdNotNull(authorId, PageRequest.of(page, size))
                .stream()
                .map(ReviewResponse::fromEntityToDto)
                .toList();

        if (reviews.isEmpty()) {
            log.warn("no PERSON reviews found for authorId: {}", authorId);
        }
        return reviews;
    }

    @Override
    public Boolean hasReviewsByAuthorId(UUID personId, UUID authorId) {
        List<Review> reviews = repository.findByAuthorId(authorId);
        if (reviews == null || reviews.isEmpty()) {
            return false;
        }
        return reviews.stream()
                .anyMatch(review -> personId.equals(review.getPersonId()));
    }

    @Override
    public ReviewResponse getReviewById(UUID reviewId) {
        Review review = repository.findById(reviewId).orElseThrow(() -> new ReviewNotFoundException("Review not found, may be it is deleted"));
        ReviewResponse reviewResponse = ReviewResponse.fromEntityToDto(review);
        if (reviewResponse == null) {
            log.warn("no review found for Id: {}", reviewId);
        }
        return reviewResponse;
    }

    @Override
    public List<ReviewResponse> getAllReviewsPaginated(int page, int size) {
        log.info("getting all reviews paginated");
        List<ReviewResponse> reviews = repository.findAll(PageRequest.of(page, size)).getContent().stream()
                .map(ReviewResponse::fromEntityToDto)
                .toList();
        if (reviews.isEmpty()) {
            log.warn("no reviews found");
        }
        return reviews;
    }

    @Override
    public void deleteReview(UUID id) {
        log.info("deleting review with id: {}", id);
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID reviewId) {
        log.info("checking if review exists with id: {}", reviewId);
        return repository.existsById(reviewId);
    }

    @Override
    public UUID getAuthorById(UUID reviewId) {
        log.info("getting author id for review: {}", reviewId);
        return repository.findById(reviewId)
                .map(Review::getAuthorId)
                .orElse(null);
    }

    @Override
    public void deleteByAuthorId(UUID authorId) {
        log.info("deleting reviews for authorId: {}", authorId);
        repository.deleteByAuthorId(authorId);
    }
}
