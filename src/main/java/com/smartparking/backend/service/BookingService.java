package com.smartparking.backend.service;

import com.smartparking.backend.dto.BookingRequest;
import com.smartparking.backend.dto.BookingResponse;
import com.smartparking.backend.model.*;
import com.smartparking.backend.repository.BookingRepository;
import com.smartparking.backend.repository.ParkingSlotRepository;
import com.smartparking.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final UserRepository userRepository;

    // ================= CREATE BOOKING =================
    @Transactional
    public BookingResponse createBooking(BookingRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ParkingSlot slot = parkingSlotRepository
                .findFirstByParkingPlace_IdAndVehicleTypeAndAvailableTrue(
                        request.getParkingPlaceId(),
                        request.getVehicleType()
                )
                .orElseThrow(() -> new RuntimeException("No available slots"));

        slot.setAvailable(false);
        parkingSlotRepository.save(slot);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSlot(slot);
        booking.setVehicleType(request.getVehicleType());
        booking.setStartTime(request.getStartTime());
        booking.setEndTime(request.getEndTime());

        bookingRepository.save(booking);

        return new BookingResponse(
                booking.getId(),                          // bookingId
                slot.getId(),                             // slotId
                slot.getParkingPlace().getName(),         // parkingPlaceName
                slot.getParkingPlace().getCity().getName(), // cityName
                booking.getStartTime(),                   // startTime
                booking.getEndTime(),                     // endTime
                booking.getVehicleType()                  // ✅ REQUIRED 7th ARG
        );

    }

    // ================= MY BOOKINGS =================
    public List<Booking> getUserBookings(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookingRepository.findAllByUserOrderByStartTimeDesc(user);
    }

    // ================= CANCEL BOOKING =================

    @Transactional
    public void cancelBooking(Long bookingId, String email) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // 🔐 OWNERSHIP CHECK (IMPORTANT)
        if (!booking.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException("You cannot cancel this booking");
        }

        // 🔓 FREE SLOT
        ParkingSlot slot = booking.getSlot();
        slot.setAvailable(true);
        parkingSlotRepository.save(slot);

        // 🗑 DELETE BOOKING
        bookingRepository.delete(booking);
    }
}
