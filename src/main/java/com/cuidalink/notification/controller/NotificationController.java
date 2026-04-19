package com.cuidalink.notification.controller;

import com.cuidalink.notification.dto.NotificationDTO;
import com.cuidalink.notification.service.NotificationService;
import com.cuidalink.shared.dto.ApiResponse;
import com.cuidalink.shared.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
@Tag(name = "Notificaciones", description = "Centro de notificaciones del usuario")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    @Operation(summary = "Mis notificaciones")
    public ApiResponse<PageResponse<NotificationDTO>> getMyNotifications(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.ok(notificationService.getMyNotifications(page, size));
    }

    @PatchMapping("/{id}/read")
    @Operation(summary = "Marcar como leída")
    public ApiResponse<Void> markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return ApiResponse.ok(null, "Notificación marcada como leída");
    }

    @PatchMapping("/read-all")
    @Operation(summary = "Marcar todas como leídas")
    public ApiResponse<Void> markAllAsRead() {
        notificationService.markAllAsRead();
        return ApiResponse.ok(null, "Todas las notificaciones marcadas como leídas");
    }
}
