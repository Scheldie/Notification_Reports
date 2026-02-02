package com.example.notification.dto.request;

import com.example.notification.entity.Review;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ReviewRequest {

    @NotNull(message = "authorId cannot be null")
    private UUID authorId;

    @NotNull(message = "rating cannot be null")
    private float rating;

    @NotNull(message = "personId cannot be null")
    private UUID personId;

    private String comment;

    @NotNull(message = "time of create cannot be null")
    private Instant createdAt;

    private Instant updatedAt;

    public Review toEntity(){
        Review entity = new Review();
        entity.setAuthorId(authorId);
        entity.setRating(rating);
        entity.setPersonId(personId);
        entity.setComment(comment);
        entity.setCreatedAt(createdAt);
        return entity;
    }
}
