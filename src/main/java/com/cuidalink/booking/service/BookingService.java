package com.cuidalink.booking.service;

import com.cuidalink.booking.dto.BookingDTO;
import com.cuidalink.booking.dto.CreateBookingRequest;
import com.cuidalink.booking.dto.UpdateBookingStatusRequest;
import com.cuidalink.booking.entity.Booking;
import com.cuidalink.booking.entity.BookingStatus;
import com.cuidalink.booking.repository.BookingRepository;
import com.cuidalink.caregiver.entity.Caregiver;
import com.cuidalink.caregiver.service.CaregiverService;
import com.cuidalink.carerecipient.entity.CareRecipient;
import com.cuidalink.carerecipient.service.CareRecipientService;
import com.cuidalink.notification.service.NotificationService;
import com.cuidalink.security.SecurityUtils;
import com.cuidalink.shared.dto.PageResponse;
import com.cuidalink.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CareRecipientService careRecipientService;
    private final CaregiverService caregiverService;
    private final NotificationService notificationService;

    @Transactional
    public BookingDTO create(CreateBookingRequest request) {
        Long userId = SecurityUtils.getCurrentUserId();
        CareRecipient careRecipient = careRecipientService.findById(request.getCareRecipientId());

        if (!careRecipient.getFamilyUser().getId().equals(userId)) {
            throw new IllegalArgumentException("No tienes permiso para este familiar");
        }

        Caregiver caregiver = caregiverService.findById(request.getCaregiverId());

        Booking booking = Booking.builder()
                .careRecipient(careRecipient)
                .caregiver(caregiver)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .scheduleJson(request.getScheduleJson())
                .hourlyRate(request.getHourlyRate() != null ? request.getHourlyRate() : caregiver.getHourlyRate())
                .notes(request.getNotes())
                .build();

        bookingRepository.save(booking);

        notificationService.send(caregiver.getUser().getId(),
                "Nueva solicitud de servicio",
                "Has recibido una nueva solicitud de cuidado para " + careRecipient.getName(),
                com.cuidalink.notification.entity.NotificationType.BOOKING);

        return toDTO(booking);
    }

    @Transactional(readOnly = true)
    public PageResponse<BookingDTO> getMyBookings(int page, int size) {
        Long userId = SecurityUtils.getCurrentUserId();
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Booking> bookingPage = bookingRepository.findByFamilyUserId(userId, pageRequest);
        return toPageResponse(bookingPage);
    }

    @Transactional(readOnly = true)
    public BookingDTO getById(Long id) {
        Booking booking = findById(id);
        return toDTO(booking);
    }

    @Transactional
    public BookingDTO updateStatus(Long id, UpdateBookingStatusRequest request) {
        Booking booking = findById(id);
        BookingStatus newStatus = BookingStatus.valueOf(request.getStatus().toUpperCase());

        booking.setStatus(newStatus);
        bookingRepository.save(booking);

        Long recipientUserId = booking.getCareRecipient().getFamilyUser().getId();
        notificationService.send(recipientUserId,
                "Actualización de servicio",
                "El estado de tu servicio ha cambiado a: " + newStatus,
                com.cuidalink.notification.entity.NotificationType.BOOKING);

        return toDTO(booking);
    }

    public Booking findById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking no encontrado"));
    }

    private BookingDTO toDTO(Booking b) {
        return BookingDTO.builder()
                .id(b.getId())
                .careRecipientId(b.getCareRecipient().getId())
                .careRecipientName(b.getCareRecipient().getName())
                .caregiverId(b.getCaregiver().getId())
                .caregiverName(b.getCaregiver().getUser().getFullName())
                .status(b.getStatus().name())
                .startDate(b.getStartDate())
                .endDate(b.getEndDate())
                .hourlyRate(b.getHourlyRate())
                .notes(b.getNotes())
                .createdAt(b.getCreatedAt())
                .build();
    }

    private PageResponse<BookingDTO> toPageResponse(Page<Booking> page) {
        return PageResponse.<BookingDTO>builder()
                .content(page.getContent().stream().map(this::toDTO).toList())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
