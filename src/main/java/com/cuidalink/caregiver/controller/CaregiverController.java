package com.cuidalink.caregiver.controller;

import com.cuidalink.caregiver.dto.CaregiverDTO;
import com.cuidalink.caregiver.dto.CaregiverSearchCriteria;
import com.cuidalink.caregiver.dto.CreateCaregiverRequest;
import com.cuidalink.caregiver.service.CaregiverService;
import com.cuidalink.shared.dto.ApiResponse;
import com.cuidalink.shared.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/caregivers")
@RequiredArgsConstructor
@Tag(name = "Cuidadores", description = "Gestión y búsqueda de cuidadores")
public class CaregiverController {

    private final CaregiverService caregiverService;

    @GetMapping
    @Operation(summary = "Buscar cuidadores")
    public ApiResponse<PageResponse<CaregiverDTO>> search(CaregiverSearchCriteria criteria) {
        return ApiResponse.ok(caregiverService.search(criteria));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalle de un cuidador")
    public ApiResponse<CaregiverDTO> getById(@PathVariable Long id) {
        return ApiResponse.ok(caregiverService.getById(id));
    }

    @PostMapping("/profile")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CAREGIVER')")
    @Operation(summary = "Crear perfil de cuidador")
    public ApiResponse<CaregiverDTO> createProfile(@Valid @RequestBody CreateCaregiverRequest request) {
        return ApiResponse.ok(caregiverService.createProfile(request), "Perfil creado correctamente");
    }

    @GetMapping("/profile/me")
    @PreAuthorize("hasRole('CAREGIVER')")
    @Operation(summary = "Mi perfil de cuidador")
    public ApiResponse<CaregiverDTO> getMyProfile() {
        return ApiResponse.ok(caregiverService.getMyProfile());
    }
}
