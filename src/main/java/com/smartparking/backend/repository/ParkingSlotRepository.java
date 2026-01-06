package com.smartparking.backend.repository;

import com.smartparking.backend.model.ParkingSlot;
import com.smartparking.backend.model.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {

    // ✅ REAL-TIME BOOKING (user selected parking place + vehicle type)
    Optional<ParkingSlot> findFirstByParkingPlace_IdAndVehicleTypeAndAvailableTrue(
            Long parkingPlaceId,
            VehicleType vehicleType
    );

    // ✅ List all slots in a parking place
    List<ParkingSlot> findByParkingPlace_Id(Long parkingPlaceId);

    // ✅ Show only available slots (for UI display)
    List<ParkingSlot> findByParkingPlace_IdAndAvailableTrue(Long parkingPlaceId);

    // ✅ Optional: show available slots by vehicle type (UI)
    List<ParkingSlot> findByParkingPlace_IdAndVehicleTypeAndAvailableTrue(
            Long parkingPlaceId,
            VehicleType vehicleType
    );
}
