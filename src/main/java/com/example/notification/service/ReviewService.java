package com.example.notification.service;

import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.response.ReviewResponse;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface ReviewService {
    public ReviewResponse createReviewToPerson(ReviewRequest reviewRequest);
    public Map<String, Object> getRateByPersonId(UUID id);
    public List<ReviewResponse> getReviewsByPersonId(UUID id, int page, int size);
    public List<ReviewResponse> getAllReviewsPaginated(int page, int size);
    public void deleteReview(UUID id);
    public ReviewResponse getReviewById(UUID reviewId);
    public List<ReviewResponse> getReviewsByAuthorId(UUID authorId, int page, int size);
    public Boolean hasReviewsByAuthorId(UUID personId, UUID authorId);
    public boolean existsById(UUID reviewId);
    public UUID getAuthorById(UUID reviewId);
    public void deleteByAuthorId(UUID authorId);
}
