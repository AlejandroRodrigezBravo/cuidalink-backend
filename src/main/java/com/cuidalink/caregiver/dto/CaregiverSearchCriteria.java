package com.cuidalink.caregiver.dto;

import lombok.Data;

import java.util.List;

@Data
public class CaregiverSearchCriteria {
    private Double latitude;
    private Double longitude;
    private Integer radiusKm;
    private List<String> skills;
    private List<String> languages;
    private Boolean verified;
    private Integer minExperience;
    private int page = 0;
    private int size = 20;
}
