package com.cuidalink.checkin.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
public class CreateCheckInRequest {

    @NotNull(message = "La hora de llegada es obligatoria")
    private LocalTime arrivalTime;

    private LocalTime departureTime;

    @NotNull(message = "El estado de ánimo es obligatorio")
    private String mood;

    private List<String> activities;
    private Boolean medicationGiven;
    private String mealsJson;
    private String notes;
    private List<String> photoUrls;
    private boolean alertFlag;
    private String alertReason;
}
