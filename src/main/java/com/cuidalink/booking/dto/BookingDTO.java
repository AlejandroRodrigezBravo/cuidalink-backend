package com.cuidalink.booking.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class BookingDTO {
    private Long id;
    private Long careRecipientId;
    private String careRecipientName;
    private Long caregiverId;
    private String caregiverName;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal hourlyRate;
    private String notes;
    private LocalDateTime createdAt;
}
