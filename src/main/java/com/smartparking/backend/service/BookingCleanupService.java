package com.smartparking.backend.service;

import com.smartparking.backend.model.Booking;
import com.smartparking.backend.model.ParkingSlot;
import com.smartparking.backend.repository.BookingRepository;
import com.smartparking.backend.repository.ParkingSlotRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingCleanupService {

    private final BookingRepository bookingRepository;
    private final ParkingSlotRepository parkingSlotRepository;

    public BookingCleanupService(
            BookingRepository bookingRepository,
            ParkingSlotRepository parkingSlotRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.parkingSlotRepository = parkingSlotRepository;
    }

    /**
     * Runs every minute
     * Deletes expired bookings and frees slots
     */
    @Transactional
    @Scheduled(fixedRate = 60_000) // 1 minute
    public void cleanupExpiredBookings() {

        LocalDateTime now = LocalDateTime.now();

        List<Booking> expiredBookings =
                bookingRepository.findByEndTimeBefore(now);

        for (Booking booking : expiredBookings) {

            ParkingSlot slot = booking.getSlot();
            slot.setAvailable(true);
            parkingSlotRepository.save(slot);

            bookingRepository.delete(booking);
        }
    }
}
