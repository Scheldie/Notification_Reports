package com.example.notification.repository;

import com.example.notification.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.net.ContentHandler;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long>{

    Page<Review> findByShopId(Long shopId, Pageable pageable);

    Page<Review> findByPersonId(Long personId, Pageable pageable);


    Optional<Review> findById(Long reviewId);
    Page<Review> findByAuthorIdAndShopIdNotNull(Long authorId, Pageable pageable);

    // Для отзывов на пользователей (personId != null)
    Page<Review> findByAuthorIdAndPersonIdNotNull(Long authorId, Pageable pageable);
}
