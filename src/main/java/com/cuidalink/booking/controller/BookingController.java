package com.cuidalink.booking.controller;

import com.cuidalink.booking.dto.BookingDTO;
import com.cuidalink.booking.dto.CreateBookingRequest;
import com.cuidalink.booking.dto.UpdateBookingStatusRequest;
import com.cuidalink.booking.service.BookingService;
import com.cuidalink.shared.dto.ApiResponse;
import com.cuidalink.shared.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
@Tag(name = "Bookings", description = "Gestión de contrataciones de servicio")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Solicitar servicio")
    public ApiResponse<BookingDTO> create(@Valid @RequestBody CreateBookingRequest request) {
        return ApiResponse.ok(bookingService.create(request), "Solicitud enviada");
    }

    @GetMapping
    @Operation(summary = "Listar mis bookings")
    public ApiResponse<PageResponse<BookingDTO>> getMyBookings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.ok(bookingService.getMyBookings(page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalle del booking")
    public ApiResponse<BookingDTO> getById(@PathVariable Long id) {
        return ApiResponse.ok(bookingService.getById(id));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Cambiar estado del booking")
    public ApiResponse<BookingDTO> updateStatus(@PathVariable Long id,
                                                 @Valid @RequestBody UpdateBookingStatusRequest request) {
        return ApiResponse.ok(bookingService.updateStatus(id, request));
    }
}
