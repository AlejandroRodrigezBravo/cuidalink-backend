package com.cuidalink.carerecipient.controller;

import com.cuidalink.carerecipient.dto.CareRecipientDTO;
import com.cuidalink.carerecipient.dto.CreateCareRecipientRequest;
import com.cuidalink.carerecipient.service.CareRecipientService;
import com.cuidalink.shared.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/care-recipients")
@RequiredArgsConstructor
@PreAuthorize("hasRole('FAMILY')")
@Tag(name = "Familiares", description = "Gestión de personas mayores a cargo")
public class CareRecipientController {

    private final CareRecipientService careRecipientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar familiar")
    public ApiResponse<CareRecipientDTO> create(@Valid @RequestBody CreateCareRecipientRequest request) {
        return ApiResponse.ok(careRecipientService.create(request), "Familiar registrado");
    }

    @GetMapping
    @Operation(summary = "Listar mis familiares")
    public ApiResponse<List<CareRecipientDTO>> getMyRecipients() {
        return ApiResponse.ok(careRecipientService.getMyRecipients());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalle de familiar")
    public ApiResponse<CareRecipientDTO> getById(@PathVariable Long id) {
        return ApiResponse.ok(careRecipientService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar familiar")
    public ApiResponse<CareRecipientDTO> update(@PathVariable Long id,
                                                 @Valid @RequestBody CreateCareRecipientRequest request) {
        return ApiResponse.ok(careRecipientService.update(id, request));
    }
}
