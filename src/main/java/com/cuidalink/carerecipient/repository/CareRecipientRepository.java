package com.cuidalink.carerecipient.repository;

import com.cuidalink.carerecipient.entity.CareRecipient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CareRecipientRepository extends JpaRepository<CareRecipient, Long> {

    List<CareRecipient> findByFamilyUserId(Long familyUserId);
}
