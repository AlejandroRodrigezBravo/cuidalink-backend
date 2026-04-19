package com.cuidalink.notification.service;

import com.cuidalink.notification.dto.NotificationDTO;
import com.cuidalink.notification.entity.Notification;
import com.cuidalink.notification.entity.NotificationType;
import com.cuidalink.notification.repository.NotificationRepository;
import com.cuidalink.security.SecurityUtils;
import com.cuidalink.shared.dto.PageResponse;
import com.cuidalink.shared.exception.ResourceNotFoundException;
import com.cuidalink.user.entity.User;
import com.cuidalink.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Transactional
    public void send(Long userId, String title, String body, NotificationType type) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Notification notification = Notification.builder()
                .user(user)
                .type(type)
                .title(title)
                .body(body)
                .build();

        notificationRepository.save(notification);

        // TODO: Integrar envío de email y/o push notification
    }

    @Transactional(readOnly = true)
    public PageResponse<NotificationDTO> getMyNotifications(int page, int size) {
        Long userId = SecurityUtils.getCurrentUserId();
        Page<Notification> notifications = notificationRepository
                .findByUserIdOrderByCreatedAtDesc(userId, PageRequest.of(page, size));

        return PageResponse.<NotificationDTO>builder()
                .content(notifications.getContent().stream().map(this::toDTO).toList())
                .page(notifications.getNumber())
                .size(notifications.getSize())
                .totalElements(notifications.getTotalElements())
                .totalPages(notifications.getTotalPages())
                .last(notifications.isLast())
                .build();
    }

    @Transactional
    public void markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notificación no encontrada"));

        Long userId = SecurityUtils.getCurrentUserId();
        if (!notification.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("No tienes permiso");
        }

        notification.setReadStatus(true);
        notificationRepository.save(notification);
    }

    @Transactional
    public void markAllAsRead() {
        Long userId = SecurityUtils.getCurrentUserId();
        notificationRepository.markAllAsRead(userId);
    }

    private NotificationDTO toDTO(Notification n) {
        return NotificationDTO.builder()
                .id(n.getId())
                .type(n.getType().name())
                .title(n.getTitle())
                .body(n.getBody())
                .readStatus(n.isReadStatus())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
