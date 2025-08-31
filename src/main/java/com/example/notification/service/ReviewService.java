package com.example.notification.service;

import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.dto.request.ReportRequest;
import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.response.ReportResponse;
import com.example.notification.dto.response.ReviewResponse;

import java.util.List;

public interface ReviewService {
    public ReviewResponse createReviewToPerson(ReviewRequest reviewRequest);
    public ReviewResponse createReviewToShop(ReviewRequest reviewRequest);
    public List<ReviewResponse> getReviewsByShopId(Long id, int page, int size);
    public List<ReviewResponse> getReviewsByPersonId(Long id, int page, int size);
    public List<ReviewResponse> getAllReviewsPaginated(int page, int size);
    public void deleteReview(Long id);
    public ReviewResponse getReviewById(Long reviewId);
    public List<ReviewResponse> getReviewsOfShopsByAuthorId(Long authorId, int page, int size);
    public List<ReviewResponse> getReviewsOfPersonsByAuthorId(Long authorId, int page, int size);
}
