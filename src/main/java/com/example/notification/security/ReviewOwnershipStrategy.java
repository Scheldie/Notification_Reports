package com.example.notification.security;

import java.util.UUID;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import com.example.notification.repository.ReviewRepository;

@Component
@RequiredArgsConstructor
public class ReviewOwnershipStrategy implements OwnershipStrategy {

    private final ReviewRepository reviewRepository;

    @Override
    public boolean isOwner(UUID userId, UUID resourceId) {
        return reviewRepository.findById(resourceId)
                .map(review -> review.getAuthorId().equals(userId))
                .orElse(false);
    }

    @Override
    public ResourceType supports() {
        return ResourceType.REVIEW;
    }
}
