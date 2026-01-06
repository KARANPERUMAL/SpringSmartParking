package com.smartparking.backend.controller;

import com.smartparking.backend.model.ParkingSlot;
import com.smartparking.backend.service.ParkingSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
public class ParkingSlotController {

    private final ParkingSlotService parkingSlotService;

    // ✅ Get all slots by parking place
    @GetMapping("/{placeId}")
    public List<ParkingSlot> getSlots(@PathVariable Long placeId) {
        return parkingSlotService.getSlotsByPlace(placeId);
    }

    // ✅ Get only available slots by parking place
    @GetMapping("/available/{placeId}")
    public List<ParkingSlot> getAvailableSlots(@PathVariable Long placeId) {
        return parkingSlotService.getAvailableSlotsByPlace(placeId); // 🔥 FIX
    }
}
