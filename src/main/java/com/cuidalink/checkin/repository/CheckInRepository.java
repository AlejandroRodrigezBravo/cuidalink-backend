package com.cuidalink.checkin.repository;

import com.cuidalink.checkin.entity.DailyCheckIn;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface CheckInRepository extends JpaRepository<DailyCheckIn, Long> {

    Page<DailyCheckIn> findByBookingIdOrderByCheckInDateDesc(Long bookingId, Pageable pageable);

    Optional<DailyCheckIn> findByBookingIdAndCheckInDate(Long bookingId, LocalDate date);

    boolean existsByBookingIdAndCheckInDate(Long bookingId, LocalDate date);
}
