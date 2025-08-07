package com.example.notification.dto.response;

import com.example.notification.entity.Review;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ReviewResponse {
    
    @JsonProperty("id")
    private Long id;

    @JsonProperty("version")
    private Long version;

    @JsonProperty("author_id")
    private Long authorId;

    @JsonProperty("rating")
    private Long rating;

    @JsonProperty("person_id")
    private Long personId;

    @JsonProperty("shop_id")
    private Long shopId;

    @JsonProperty("comment")
    private String comment;

    public static ReviewResponse fromEntityToDto(Review review) {
        return new ReviewResponse()
            .setId(review.getId())
            .setVersion(review.getVersion())
            .setAuthorId(review.getAuthorId() != null ? review.getAuthorId() : null)
            .setRating(review.getRating())
            .setPersonId(review.getPersonId() != null ? review.getPersonId() : null)
            .setShopId(review.getShopId() != null ? review.getShopId() : null)
            .setComment(review.getComment());
    }
}
