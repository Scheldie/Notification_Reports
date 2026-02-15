package com.example.notification.controller.admin;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.example.notification.security.AuthenticatedUser;
import com.example.notification.security.CurrentUser;
import com.example.notification.security.RequireRole;
import com.example.notification.security.UserRole;
import com.example.notification.service.ReviewService;

@Slf4j
@RestController
@RequestMapping("/api/notifications/admin/reviews")
@RequiredArgsConstructor
@RequireRole({UserRole.ADMIN, UserRole.MODERATOR})
public class AdminReviewController {

    private final ReviewService reviewService;

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(
            @CurrentUser AuthenticatedUser user,
            @PathVariable UUID id) {
        log.debug("admin {} deleting review {}", user.userId(), id);
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }
}
