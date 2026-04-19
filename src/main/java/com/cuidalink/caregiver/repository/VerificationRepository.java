package com.cuidalink.caregiver.repository;

import com.cuidalink.caregiver.entity.Verification;
import com.cuidalink.caregiver.entity.VerificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VerificationRepository extends JpaRepository<Verification, Long> {

    List<Verification> findByCaregiverId(Long caregiverId);

    List<Verification> findByStatus(VerificationStatus status);
}
