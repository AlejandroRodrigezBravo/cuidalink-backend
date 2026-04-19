package com.cuidalink.booking.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateBookingStatusRequest {

    @NotBlank(message = "El estado es obligatorio")
    private String status; // ACCEPTED, ACTIVE, COMPLETED, CANCELLED
}
