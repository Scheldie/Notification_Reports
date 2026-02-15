package com.example.notification.repository;

import com.example.notification.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID>{
    
    Page<Review> findByPersonId(UUID personId, Pageable pageable);
    Optional<Review> findById(UUID reviewId);
    Page<Review> findByAuthorIdAndPersonIdNotNull(UUID authorId, Pageable pageable);

    List<Review> getReviewsByPersonId(UUID id);

    List<Review> findByAuthorId(UUID authorId);
    
    Optional<Review> findByAuthorIdAndPersonId(UUID authorId, UUID personId);
    
    boolean existsByAuthorIdAndPersonId(UUID authorId, UUID personId);
    
    void deleteByAuthorId(UUID authorId);
}
