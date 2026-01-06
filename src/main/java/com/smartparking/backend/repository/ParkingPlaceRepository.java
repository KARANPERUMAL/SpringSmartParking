package com.smartparking.backend.repository;

import com.smartparking.backend.model.ParkingPlace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParkingPlaceRepository extends JpaRepository<ParkingPlace, Long> {
    List<ParkingPlace> findByCityId(Long cityId);
}
