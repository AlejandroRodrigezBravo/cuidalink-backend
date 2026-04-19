package com.cuidalink.caregiver.service;

import com.cuidalink.caregiver.dto.CaregiverDTO;
import com.cuidalink.caregiver.dto.CaregiverSearchCriteria;
import com.cuidalink.caregiver.dto.CreateCaregiverRequest;
import com.cuidalink.caregiver.entity.Caregiver;
import com.cuidalink.caregiver.repository.CaregiverRepository;
import com.cuidalink.security.SecurityUtils;
import com.cuidalink.shared.dto.PageResponse;
import com.cuidalink.shared.exception.ConflictException;
import com.cuidalink.shared.exception.ResourceNotFoundException;
import com.cuidalink.user.entity.User;
import com.cuidalink.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CaregiverService {

    private final CaregiverRepository caregiverRepository;
    private final UserService userService;

    @Transactional
    public CaregiverDTO createProfile(CreateCaregiverRequest request) {
        Long userId = SecurityUtils.getCurrentUserId();

        if (caregiverRepository.existsByUserId(userId)) {
            throw new ConflictException("Ya tienes un perfil de cuidador");
        }

        User user = userService.findUserById(userId);

        Caregiver caregiver = Caregiver.builder()
                .user(user)
                .bio(request.getBio())
                .experienceYears(request.getExperienceYears())
                .hourlyRate(request.getHourlyRate())
                .address(request.getAddress())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .skills(request.getSkills())
                .languages(request.getLanguages())
                .maxDistanceKm(request.getMaxDistanceKm() != null ? request.getMaxDistanceKm() : 15)
                .build();

        caregiverRepository.save(caregiver);
        return toDTO(caregiver);
    }

    @Transactional(readOnly = true)
    public CaregiverDTO getById(Long id) {
        Caregiver caregiver = findById(id);
        return toDTO(caregiver);
    }

    @Transactional(readOnly = true)
    public CaregiverDTO getMyProfile() {
        Long userId = SecurityUtils.getCurrentUserId();
        Caregiver caregiver = caregiverRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil de cuidador no encontrado"));
        return toDTO(caregiver);
    }

    @Transactional(readOnly = true)
    public PageResponse<CaregiverDTO> search(CaregiverSearchCriteria criteria) {
        PageRequest pageRequest = PageRequest.of(criteria.getPage(), criteria.getSize());
        Page<Caregiver> page;

        if (criteria.getLatitude() != null && criteria.getLongitude() != null && criteria.getRadiusKm() != null) {
            page = caregiverRepository.findNearby(
                    criteria.getLatitude(),
                    criteria.getLongitude(),
                    criteria.getRadiusKm(),
                    pageRequest);
        } else {
            page = caregiverRepository.searchCaregivers(
                    criteria.getVerified(),
                    criteria.getMinExperience(),
                    pageRequest);
        }

        return PageResponse.<CaregiverDTO>builder()
                .content(page.getContent().stream().map(this::toDTO).toList())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }

    public Caregiver findById(Long id) {
        return caregiverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuidador no encontrado"));
    }

    public Caregiver findByUserId(Long userId) {
        return caregiverRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil de cuidador no encontrado"));
    }

    private CaregiverDTO toDTO(Caregiver c) {
        return CaregiverDTO.builder()
                .id(c.getId())
                .userId(c.getUser().getId())
                .fullName(c.getUser().getFullName())
                .avatarUrl(c.getUser().getAvatarUrl())
                .bio(c.getBio())
                .experienceYears(c.getExperienceYears())
                .hourlyRate(c.getHourlyRate())
                .address(c.getAddress())
                .latitude(c.getLatitude())
                .longitude(c.getLongitude())
                .skills(c.getSkills())
                .languages(c.getLanguages())
                .verified(c.isVerified())
                .score(c.getScore())
                .totalReviews(c.getTotalReviews())
                .active(c.isActive())
                .build();
    }
}
