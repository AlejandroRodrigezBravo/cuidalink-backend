package com.cuidalink.checkin.controller;

import com.cuidalink.checkin.dto.CheckInDTO;
import com.cuidalink.checkin.dto.CreateCheckInRequest;
import com.cuidalink.checkin.service.CheckInService;
import com.cuidalink.shared.dto.ApiResponse;
import com.cuidalink.shared.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookings/{bookingId}/check-ins")
@RequiredArgsConstructor
@Tag(name = "Check-ins", description = "Registro diario del cuidador")
public class CheckInController {

    private final CheckInService checkInService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar check-in diario")
    public ApiResponse<CheckInDTO> create(@PathVariable Long bookingId,
                                           @Valid @RequestBody CreateCheckInRequest request) {
        return ApiResponse.ok(checkInService.create(bookingId, request), "Check-in registrado");
    }

    @GetMapping
    @Operation(summary = "Historial de check-ins")
    public ApiResponse<PageResponse<CheckInDTO>> getByBooking(
            @PathVariable Long bookingId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "30") int size) {
        return ApiResponse.ok(checkInService.getByBooking(bookingId, page, size));
    }

    @GetMapping("/today")
    @Operation(summary = "Check-in de hoy")
    public ApiResponse<CheckInDTO> getToday(@PathVariable Long bookingId) {
        return ApiResponse.ok(checkInService.getToday(bookingId));
    }
}
