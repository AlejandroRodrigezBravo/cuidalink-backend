package com.cuidalink.checkin.service;

import com.cuidalink.booking.entity.Booking;
import com.cuidalink.booking.entity.BookingStatus;
import com.cuidalink.booking.service.BookingService;
import com.cuidalink.caregiver.entity.Caregiver;
import com.cuidalink.caregiver.service.CaregiverService;
import com.cuidalink.checkin.dto.CheckInDTO;
import com.cuidalink.checkin.dto.CreateCheckInRequest;
import com.cuidalink.checkin.entity.DailyCheckIn;
import com.cuidalink.checkin.entity.Mood;
import com.cuidalink.checkin.repository.CheckInRepository;
import com.cuidalink.notification.entity.NotificationType;
import com.cuidalink.notification.service.NotificationService;
import com.cuidalink.security.SecurityUtils;
import com.cuidalink.shared.dto.PageResponse;
import com.cuidalink.shared.exception.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CheckInService {

    private final CheckInRepository checkInRepository;
    private final BookingService bookingService;
    private final CaregiverService caregiverService;
    private final NotificationService notificationService;

    @Transactional
    public CheckInDTO create(Long bookingId, CreateCheckInRequest request) {
        Long userId = SecurityUtils.getCurrentUserId();
        Booking booking = bookingService.findById(bookingId);
        Caregiver caregiver = caregiverService.findByUserId(userId);

        if (!booking.getCaregiver().getId().equals(caregiver.getId())) {
            throw new IllegalArgumentException("Este booking no te pertenece");
        }

        if (booking.getStatus() != BookingStatus.ACTIVE) {
            throw new IllegalArgumentException("El booking no está activo");
        }

        LocalDate today = LocalDate.now();
        if (checkInRepository.existsByBookingIdAndCheckInDate(bookingId, today)) {
            throw new ConflictException("Ya has hecho check-in hoy para este servicio");
        }

        DailyCheckIn checkIn = DailyCheckIn.builder()
                .booking(booking)
                .caregiver(caregiver)
                .checkInDate(today)
                .arrivalTime(request.getArrivalTime())
                .departureTime(request.getDepartureTime())
                .mood(Mood.valueOf(request.getMood().toUpperCase()))
                .activities(request.getActivities())
                .medicationGiven(request.getMedicationGiven())
                .mealsJson(request.getMealsJson())
                .notes(request.getNotes())
                .photoUrls(request.getPhotoUrls())
                .alertFlag(request.isAlertFlag())
                .alertReason(request.getAlertReason())
                .build();

        checkInRepository.save(checkIn);

        // Notificar a la familia
        Long familyUserId = booking.getCareRecipient().getFamilyUser().getId();
        String title = checkIn.isAlertFlag() ? "⚠️ Alerta en check-in" : "Check-in registrado";
        String body = caregiver.getUser().getFirstName() + " ha registrado el check-in de "
                + booking.getCareRecipient().getName();

        NotificationType type = checkIn.isAlertFlag() ? NotificationType.ALERT : NotificationType.CHECK_IN;
        notificationService.send(familyUserId, title, body, type);

        return toDTO(checkIn);
    }

    @Transactional(readOnly = true)
    public PageResponse<CheckInDTO> getByBooking(Long bookingId, int page, int size) {
        Page<DailyCheckIn> checkIns = checkInRepository
                .findByBookingIdOrderByCheckInDateDesc(bookingId, PageRequest.of(page, size));

        return PageResponse.<CheckInDTO>builder()
                .content(checkIns.getContent().stream().map(this::toDTO).toList())
                .page(checkIns.getNumber())
                .size(checkIns.getSize())
                .totalElements(checkIns.getTotalElements())
                .totalPages(checkIns.getTotalPages())
                .last(checkIns.isLast())
                .build();
    }

    @Transactional(readOnly = true)
    public CheckInDTO getToday(Long bookingId) {
        return checkInRepository.findByBookingIdAndCheckInDate(bookingId, LocalDate.now())
                .map(this::toDTO)
                .orElse(null);
    }

    private CheckInDTO toDTO(DailyCheckIn c) {
        return CheckInDTO.builder()
                .id(c.getId())
                .bookingId(c.getBooking().getId())
                .caregiverId(c.getCaregiver().getId())
                .caregiverName(c.getCaregiver().getUser().getFullName())
                .checkInDate(c.getCheckInDate())
                .arrivalTime(c.getArrivalTime())
                .departureTime(c.getDepartureTime())
                .mood(c.getMood().name())
                .activities(c.getActivities())
                .medicationGiven(c.getMedicationGiven())
                .mealsJson(c.getMealsJson())
                .notes(c.getNotes())
                .photoUrls(c.getPhotoUrls())
                .alertFlag(c.isAlertFlag())
                .alertReason(c.getAlertReason())
                .createdAt(c.getCreatedAt())
                .build();
    }
}
