package com.smartparking.backend.dto;

import com.smartparking.backend.model.VehicleType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingRequest {

    private Long cityId;           // 👈 user selects
    private Long parkingPlaceId;   // 👈 user selects
    private VehicleType vehicleType;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
