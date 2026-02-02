package com.example.notification.dto.response;

import com.example.notification.entity.Review;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.Instant;
import java.util.UUID;

@Data
@Accessors(chain = true)
public class ReviewResponse {
    
    @JsonProperty("id")
    private Long id;

    @JsonProperty("version")
    private Long version;

    @JsonProperty("author_id")
    private UUID authorId;

    @JsonProperty("rating")
    private float rating;

    @JsonProperty("person_id")
    private UUID personId;

    @JsonProperty("created_at")
    private Instant createdAt;

    @JsonProperty("updated_at")
    private Instant updatedAt;

    @JsonProperty("comment")
    private String comment;

    public static ReviewResponse fromEntityToDto(Review review) {
        return new ReviewResponse()
            .setId(review.getId())
            .setVersion(review.getVersion())
            .setAuthorId(review.getAuthorId() != null ? review.getAuthorId() : null)
            .setRating(review.getRating())
            .setPersonId(review.getPersonId() != null ? review.getPersonId() : null)
            .setCreatedAt(review.getCreatedAt() != null ? review.getCreatedAt() : Instant.now())
            .setUpdatedAt(review.getUpdatedAt())
            .setComment(review.getComment());
    }
}
