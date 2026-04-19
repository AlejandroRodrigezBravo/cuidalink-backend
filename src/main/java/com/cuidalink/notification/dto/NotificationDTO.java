package com.cuidalink.notification.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class NotificationDTO {
    private Long id;
    private String type;
    private String title;
    private String body;
    private boolean readStatus;
    private LocalDateTime createdAt;
}
