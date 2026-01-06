package com.smartparking.backend.service;

import com.smartparking.backend.model.ParkingSlot;
import com.smartparking.backend.repository.ParkingSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingSlotService {

    private final ParkingSlotRepository parkingSlotRepository;

    // ✅ Get all slots for a parking place
    public List<ParkingSlot> getSlotsByPlace(Long placeId) {
        return parkingSlotRepository.findByParkingPlace_Id(placeId);
    }

    // ✅ Get only available slots
    public List<ParkingSlot> getAvailableSlotsByPlace(Long placeId) {
        return parkingSlotRepository.findByParkingPlace_IdAndAvailableTrue(placeId);
    }
}
