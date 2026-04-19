package com.cuidalink.admin.service;

import com.cuidalink.admin.dto.DashboardDTO;
import com.cuidalink.booking.entity.BookingStatus;
import com.cuidalink.booking.repository.BookingRepository;
import com.cuidalink.caregiver.entity.VerificationStatus;
import com.cuidalink.caregiver.repository.CaregiverRepository;
import com.cuidalink.caregiver.repository.VerificationRepository;
import com.cuidalink.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final CaregiverRepository caregiverRepository;
    private final BookingRepository bookingRepository;
    private final VerificationRepository verificationRepository;

    @Transactional(readOnly = true)
    public DashboardDTO getDashboard() {
        return DashboardDTO.builder()
                .totalUsers(userRepository.count())
                .totalCaregivers(caregiverRepository.count())
                .totalBookings(bookingRepository.count())
                .activeBookings(bookingRepository.countByStatus(BookingStatus.ACTIVE))
                .pendingVerifications(verificationRepository.findByStatus(VerificationStatus.PENDING).size())
                .build();
    }
}
