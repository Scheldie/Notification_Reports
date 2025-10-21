package com.example.notification.serviceImpl;

import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.response.ReviewResponse;
import com.example.notification.entity.Review;
import com.example.notification.repository.ReviewRepository;
import com.example.notification.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repository;

    @Override
    public ReviewResponse createReviewToPerson(ReviewRequest reviewRequest) {
        log.info("creating review to person: personId={}, authorId={}", reviewRequest.getPersonId(), reviewRequest.getAuthorId());

        Review review = new Review();
            review.setAuthorId(reviewRequest.getAuthorId());
            review.setComment(reviewRequest.getComment());
            review.setRating(reviewRequest.getRating());
            review.setPersonId(reviewRequest.getPersonId());

        return ReviewResponse.fromEntityToDto(repository.saveAndFlush(review));
    }


    @Override
    public List<ReviewResponse> getReviewsByPersonId(Long id, int page, int size) {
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
    public Map<String, Object> getRateByPersonId(Long id) {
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
    public List<ReviewResponse> getReviewsByAuthorId(Long authorId, int page, int size) {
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
    public Boolean hasReviewsByAuthorId(Long authorId, Long personId) {
        List<ReviewResponse> reviews = repository.findByAuthorId(authorId);
        if (reviews == null || reviews.isEmpty()) {
            return false;
        }
        return reviews.stream()
                .anyMatch(review -> personId.equals(review.getPersonId()));
    }

    @Override
    public ReviewResponse getReviewById(Long reviewId) {
        ReviewResponse review = ReviewResponse.fromEntityToDto(repository.findById(reviewId).orElse(null));
        if (review == null) {
            log.warn("no review found for Id: {}", reviewId);
        }
        return review;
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
    public void deleteReview(Long id) {
        log.info("deleting review with id: {}", id);
        repository.deleteById(id);
    }
}
