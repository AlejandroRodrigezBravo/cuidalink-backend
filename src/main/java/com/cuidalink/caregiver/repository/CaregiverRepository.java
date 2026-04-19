package com.cuidalink.caregiver.repository;

import com.cuidalink.caregiver.entity.Caregiver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CaregiverRepository extends JpaRepository<Caregiver, Long> {

    Optional<Caregiver> findByUserId(Long userId);

    boolean existsByUserId(Long userId);

    @Query("""
            SELECT c FROM Caregiver c
            JOIN FETCH c.user u
            WHERE c.active = true
            AND (:verified IS NULL OR c.verified = :verified)
            AND (:minExperience IS NULL OR c.experienceYears >= :minExperience)
            ORDER BY c.score DESC, c.totalReviews DESC
            """)
    Page<Caregiver> searchCaregivers(
            @Param("verified") Boolean verified,
            @Param("minExperience") Integer minExperience,
            Pageable pageable);

    @Query("""
            SELECT c FROM Caregiver c
            JOIN FETCH c.user u
            WHERE c.active = true AND c.verified = true
            AND (6371 * acos(cos(radians(:lat)) * cos(radians(c.latitude))
                * cos(radians(c.longitude) - radians(:lng))
                + sin(radians(:lat)) * sin(radians(c.latitude)))) <= :radius
            ORDER BY c.score DESC
            """)
    Page<Caregiver> findNearby(
            @Param("lat") double latitude,
            @Param("lng") double longitude,
            @Param("radius") int radiusKm,
            Pageable pageable);
}
