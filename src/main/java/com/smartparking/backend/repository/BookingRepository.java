package com.smartparking.backend.repository;

import com.smartparking.backend.model.Booking;
import com.smartparking.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByUserOrderByStartTimeDesc(User user);

    // NEW – for auto cleanup
    List<Booking> findByEndTimeBefore(LocalDateTime time);
}
