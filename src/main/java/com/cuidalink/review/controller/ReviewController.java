package com.cuidalink.review.controller;

import com.cuidalink.review.dto.CreateReviewRequest;
import com.cuidalink.review.dto.ReviewDTO;
import com.cuidalink.review.service.ReviewService;
import com.cuidalink.shared.dto.ApiResponse;
import com.cuidalink.shared.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "Reviews", description = "Valoraciones de cuidadores")
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/api/v1/bookings/{bookingId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Valorar un servicio")
    public ApiResponse<ReviewDTO> create(@PathVariable Long bookingId,
                                          @Valid @RequestBody CreateReviewRequest request) {
        return ApiResponse.ok(reviewService.create(bookingId, request), "Valoración enviada");
    }

    @GetMapping("/api/v1/caregivers/{caregiverId}/reviews")
    @Operation(summary = "Ver valoraciones de un cuidador")
    public ApiResponse<PageResponse<ReviewDTO>> getByCaregiverId(
            @PathVariable Long caregiverId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.ok(reviewService.getByCaregiverId(caregiverId, page, size));
    }
}
