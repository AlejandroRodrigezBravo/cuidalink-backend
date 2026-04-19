package com.cuidalink.carerecipient.service;

import com.cuidalink.carerecipient.dto.CareRecipientDTO;
import com.cuidalink.carerecipient.dto.CreateCareRecipientRequest;
import com.cuidalink.carerecipient.entity.CareRecipient;
import com.cuidalink.carerecipient.entity.DependencyLevel;
import com.cuidalink.carerecipient.repository.CareRecipientRepository;
import com.cuidalink.security.SecurityUtils;
import com.cuidalink.shared.exception.ResourceNotFoundException;
import com.cuidalink.user.entity.User;
import com.cuidalink.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CareRecipientService {

    private final CareRecipientRepository careRecipientRepository;
    private final UserService userService;

    @Transactional
    public CareRecipientDTO create(CreateCareRecipientRequest request) {
        Long userId = SecurityUtils.getCurrentUserId();
        User familyUser = userService.findUserById(userId);

        CareRecipient careRecipient = CareRecipient.builder()
                .familyUser(familyUser)
                .name(request.getName())
                .age(request.getAge())
                .dependencyLevel(DependencyLevel.valueOf(request.getDependencyLevel().toUpperCase()))
                .conditions(request.getConditions())
                .medications(request.getMedications())
                .notes(request.getNotes())
                .address(request.getAddress())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .build();

        careRecipientRepository.save(careRecipient);
        return toDTO(careRecipient);
    }

    @Transactional(readOnly = true)
    public List<CareRecipientDTO> getMyRecipients() {
        Long userId = SecurityUtils.getCurrentUserId();
        return careRecipientRepository.findByFamilyUserId(userId).stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public CareRecipientDTO getById(Long id) {
        CareRecipient cr = findById(id);
        return toDTO(cr);
    }

    @Transactional
    public CareRecipientDTO update(Long id, CreateCareRecipientRequest request) {
        CareRecipient cr = findById(id);
        Long userId = SecurityUtils.getCurrentUserId();

        if (!cr.getFamilyUser().getId().equals(userId)) {
            throw new IllegalArgumentException("No tienes permiso para modificar este registro");
        }

        cr.setName(request.getName());
        cr.setAge(request.getAge());
        cr.setDependencyLevel(DependencyLevel.valueOf(request.getDependencyLevel().toUpperCase()));
        cr.setConditions(request.getConditions());
        cr.setMedications(request.getMedications());
        cr.setNotes(request.getNotes());
        cr.setAddress(request.getAddress());
        cr.setLatitude(request.getLatitude());
        cr.setLongitude(request.getLongitude());

        careRecipientRepository.save(cr);
        return toDTO(cr);
    }

    public CareRecipient findById(Long id) {
        return careRecipientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Familiar no encontrado"));
    }

    private CareRecipientDTO toDTO(CareRecipient cr) {
        return CareRecipientDTO.builder()
                .id(cr.getId())
                .familyUserId(cr.getFamilyUser().getId())
                .name(cr.getName())
                .age(cr.getAge())
                .dependencyLevel(cr.getDependencyLevel().name())
                .conditions(cr.getConditions())
                .medications(cr.getMedications())
                .notes(cr.getNotes())
                .address(cr.getAddress())
                .latitude(cr.getLatitude())
                .longitude(cr.getLongitude())
                .build();
    }
}
