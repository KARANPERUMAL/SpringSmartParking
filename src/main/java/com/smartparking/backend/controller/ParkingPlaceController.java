package com.smartparking.backend.controller;

import com.smartparking.backend.model.ParkingPlace;
import com.smartparking.backend.service.ParkingPlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/places")
@RequiredArgsConstructor
public class ParkingPlaceController {

    private final ParkingPlaceService parkingPlaceService;

    @GetMapping("/{cityId}")
    public List<ParkingPlace> getPlaces(@PathVariable Long cityId) {
        return parkingPlaceService.getPlacesByCity(cityId);
    }
}

