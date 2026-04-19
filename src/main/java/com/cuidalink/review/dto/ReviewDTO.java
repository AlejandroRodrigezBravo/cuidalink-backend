package com.cuidalink.review.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ReviewDTO {
    private Long id;
    private Long bookingId;
    private Long reviewerId;
    private String reviewerName;
    private Long caregiverId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
}
