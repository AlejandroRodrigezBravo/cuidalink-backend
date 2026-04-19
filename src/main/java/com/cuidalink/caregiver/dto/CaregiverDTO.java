package com.cuidalink.caregiver.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class CaregiverDTO {
    private Long id;
    private Long userId;
    private String fullName;
    private String avatarUrl;
    private String bio;
    private Integer experienceYears;
    private BigDecimal hourlyRate;
    private String address;
    private Double latitude;
    private Double longitude;
    private List<String> skills;
    private List<String> languages;
    private boolean verified;
    private BigDecimal score;
    private Integer totalReviews;
    private boolean active;
}
