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
    public void deleteReview(Long id);
    public ReviewResponse getReviewById(Long reviewId);
    public List<ReviewResponse> getReviewsByAuthorId(UUID authorId, int page, int size);
    public Boolean hasReviewsByAuthorId(UUID personId, UUID authorId);
}
