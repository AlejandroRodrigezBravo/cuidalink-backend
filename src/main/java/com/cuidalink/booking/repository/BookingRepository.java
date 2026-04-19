package com.cuidalink.booking.repository;

import com.cuidalink.booking.entity.Booking;
import com.cuidalink.booking.entity.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("SELECT b FROM Booking b WHERE b.careRecipient.familyUser.id = :userId")
    Page<Booking> findByFamilyUserId(@Param("userId") Long userId, Pageable pageable);

    Page<Booking> findByCaregiverId(Long caregiverId, Pageable pageable);

    Page<Booking> findByStatus(BookingStatus status, Pageable pageable);

    long countByStatus(BookingStatus status);
}
