package com.cuidalink.caregiver.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateCaregiverRequest {

    private String bio;

    @Min(0)
    @Max(50)
    private Integer experienceYears;

    @NotNull(message = "La tarifa por hora es obligatoria")
    @DecimalMin(value = "5.0", message = "La tarifa mínima es 5€/h")
    private BigDecimal hourlyRate;

    @NotBlank(message = "La dirección es obligatoria")
    private String address;

    private Double latitude;
    private Double longitude;

    private List<String> skills;
    private List<String> languages;

    @Min(1)
    @Max(100)
    private Integer maxDistanceKm;
}
