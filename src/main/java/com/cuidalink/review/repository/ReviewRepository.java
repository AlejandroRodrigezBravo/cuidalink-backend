package com.cuidalink.review.repository;

import com.cuidalink.review.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    Page<Review> findByCaregiverIdOrderByCreatedAtDesc(Long caregiverId, Pageable pageable);

    boolean existsByBookingId(Long bookingId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.caregiver.id = :caregiverId")
    Double getAverageRatingByCaregiverId(@Param("caregiverId") Long caregiverId);
}
