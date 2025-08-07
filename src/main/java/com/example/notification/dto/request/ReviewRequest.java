package com.example.notification.dto.request;

import com.example.notification.entity.Review;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ReviewRequest {

    @NotNull(message = "authorId cannot be null")
    private Long authorId;

    @NotNull(message = "rating cannot be null")
    private Long rating;

    private Long personId;

    private Long shopId;

    private String comment;

    public Review toEntity(){
        Review entity = new Review();
        entity.setAuthorId(authorId);
        entity.setRating(rating);
        entity.setPersonId(personId != null ? personId: null);
        entity.setShopId(shopId != null ? shopId : null);
        entity.setComment(comment);
        return entity;
    }

    @AssertTrue(message = "exactly one of personId or shopId must be provided")
    private boolean isPersonXorShop() {
        return (personId != null) ^ (shopId != null);
    }
}
