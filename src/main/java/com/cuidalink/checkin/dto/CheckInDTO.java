package com.cuidalink.checkin.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder
public class CheckInDTO {
    private Long id;
    private Long bookingId;
    private Long caregiverId;
    private String caregiverName;
    private LocalDate checkInDate;
    private LocalTime arrivalTime;
    private LocalTime departureTime;
    private String mood;
    private List<String> activities;
    private Boolean medicationGiven;
    private String mealsJson;
    private String notes;
    private List<String> photoUrls;
    private boolean alertFlag;
    private String alertReason;
    private LocalDateTime createdAt;
}
