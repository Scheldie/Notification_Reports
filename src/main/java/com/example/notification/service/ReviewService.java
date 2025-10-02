package com.example.notification.service;

import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.dto.request.ReportRequest;
import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.response.ReportResponse;
import com.example.notification.dto.response.ReviewResponse;

import java.util.List;
import java.util.Map;

public interface ReviewService {
    public ReviewResponse createReviewToPerson(ReviewRequest reviewRequest);
    public Map<String, Object> getRateByPersonId(Long id);
    public List<ReviewResponse> getReviewsByPersonId(Long id, int page, int size);
    public List<ReviewResponse> getAllReviewsPaginated(int page, int size);
    public void deleteReview(Long id);
    public ReviewResponse getReviewById(Long reviewId);
    public List<ReviewResponse> getReviewsOfPersonsByAuthorId(Long authorId, int page, int size);
}
