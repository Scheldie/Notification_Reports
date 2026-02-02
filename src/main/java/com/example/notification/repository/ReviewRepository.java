package com.example.notification.repository;

import com.example.notification.dto.response.ReviewResponse;
import com.example.notification.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long>{
    
    Page<Review> findByPersonId(UUID personId, Pageable pageable);
    Optional<Review> findById(Long reviewId);
    Page<Review> findByAuthorIdAndPersonIdNotNull(UUID authorId, Pageable pageable);

    List<Review> getReviewsByPersonId(UUID id);

    List<Review> findByAuthorId(UUID authorId);
}
