package com.smartparking.backend.service;

import com.smartparking.backend.model.ParkingPlace;
import com.smartparking.backend.repository.ParkingPlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingPlaceService {

    private final ParkingPlaceRepository parkingPlaceRepository;

    public List<ParkingPlace> getPlacesByCity(Long cityId) {
        return parkingPlaceRepository.findByCityId(cityId);
    }
}
