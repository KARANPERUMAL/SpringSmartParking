package com.smartparking.backend.controller;

import com.smartparking.backend.dto.BookingRequest;
import com.smartparking.backend.dto.BookingResponse;
import com.smartparking.backend.model.Booking;
import com.smartparking.backend.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // ================= CREATE BOOKING =================
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @RequestBody BookingRequest request,
            Authentication authentication
    ) {
        System.out.println("AUTH USER = "+ authentication.getName());
        return ResponseEntity.ok(
                bookingService.createBooking(request, authentication.getName())
        );
    }

    // ================= MY BOOKINGS =================
    @GetMapping("/my")
    public List<Booking> myBookings(Authentication authentication) {
        return bookingService.getUserBookings(authentication.getName());
    }

    // ================= CANCEL BOOKING =================
    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable Long id,
            Authentication authentication
    ) {
        bookingService.cancelBooking(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
