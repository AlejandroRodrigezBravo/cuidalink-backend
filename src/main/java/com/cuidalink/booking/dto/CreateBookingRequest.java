package com.cuidalink.booking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CreateBookingRequest {

    @NotNull(message = "El care recipient es obligatorio")
    private Long careRecipientId;

    @NotNull(message = "El cuidador es obligatorio")
    private Long caregiverId;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate startDate;

    private LocalDate endDate;
    private String scheduleJson;
    private BigDecimal hourlyRate;
    private String notes;
}
