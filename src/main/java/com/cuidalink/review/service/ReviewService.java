package com.cuidalink.review.service;

import com.cuidalink.booking.entity.Booking;
import com.cuidalink.booking.entity.BookingStatus;
import com.cuidalink.booking.service.BookingService;
import com.cuidalink.caregiver.entity.Caregiver;
import com.cuidalink.caregiver.repository.CaregiverRepository;
import com.cuidalink.review.dto.CreateReviewRequest;
import com.cuidalink.review.dto.ReviewDTO;
import com.cuidalink.review.entity.Review;
import com.cuidalink.review.repository.ReviewRepository;
import com.cuidalink.security.SecurityUtils;
import com.cuidalink.shared.dto.PageResponse;
import com.cuidalink.shared.exception.ConflictException;
import com.cuidalink.user.entity.User;
import com.cuidalink.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookingService bookingService;
    private final UserService userService;
    private final CaregiverRepository caregiverRepository;

    @Transactional
    public ReviewDTO create(Long bookingId, CreateReviewRequest request) {
        Long userId = SecurityUtils.getCurrentUserId();
        Booking booking = bookingService.findById(bookingId);

        if (!booking.getCareRecipient().getFamilyUser().getId().equals(userId)) {
            throw new IllegalArgumentException("No puedes valorar este servicio");
        }

        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new IllegalArgumentException("Solo puedes valorar servicios completados");
        }

        if (reviewRepository.existsByBookingId(bookingId)) {
            throw new ConflictException("Ya has valorado este servicio");
        }

        User reviewer = userService.findUserById(userId);
        Caregiver caregiver = booking.getCaregiver();

        Review review = Review.builder()
                .booking(booking)
                .reviewer(reviewer)
                .caregiver(caregiver)
                .rating(request.getRating())
                .comment(request.getComment())
                .build();

        reviewRepository.save(review);

        // Actualizar score del cuidador
        Double avgRating = reviewRepository.getAverageRatingByCaregiverId(caregiver.getId());
        if (avgRating != null) {
            caregiver.setScore(BigDecimal.valueOf(avgRating));
            caregiver.setTotalReviews(caregiver.getTotalReviews() + 1);
            caregiverRepository.save(caregiver);
        }

        return toDTO(review);
    }

    @Transactional(readOnly = true)
    public PageResponse<ReviewDTO> getByCaregiverId(Long caregiverId, int page, int size) {
        Page<Review> reviews = reviewRepository
                .findByCaregiverIdOrderByCreatedAtDesc(caregiverId, PageRequest.of(page, size));

        return PageResponse.<ReviewDTO>builder()
                .content(reviews.getContent().stream().map(this::toDTO).toList())
                .page(reviews.getNumber())
                .size(reviews.getSize())
                .totalElements(reviews.getTotalElements())
                .totalPages(reviews.getTotalPages())
                .last(reviews.isLast())
                .build();
    }

    private ReviewDTO toDTO(Review r) {
        return ReviewDTO.builder()
                .id(r.getId())
                .bookingId(r.getBooking().getId())
                .reviewerId(r.getReviewer().getId())
                .reviewerName(r.getReviewer().getFullName())
                .caregiverId(r.getCaregiver().getId())
                .rating(r.getRating())
                .comment(r.getComment())
                .createdAt(r.getCreatedAt())
                .build();
    }
}
