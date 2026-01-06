package com.smartparking.backend.dto;

import com.smartparking.backend.model.VehicleType;
import java.time.LocalDateTime;

public class BookingResponse {

    private Long bookingId;
    private Long slotId;
    private String parkingPlaceName;
    private String cityName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private VehicleType vehicleType;

    public BookingResponse() {}

    public BookingResponse(
            Long bookingId,
            Long slotId,
            String parkingPlaceName,
            String cityName,
            LocalDateTime startTime,
            LocalDateTime endTime,
            VehicleType vehicleType
    ) {
        this.bookingId = bookingId;
        this.slotId = slotId;
        this.parkingPlaceName = parkingPlaceName;
        this.cityName = cityName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.vehicleType = vehicleType;
    }

    public Long getBookingId() { return bookingId; }
    public Long getSlotId() { return slotId; }
    public String getParkingPlaceName() { return parkingPlaceName; }
    public String getCityName() { return cityName; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public VehicleType getVehicleType() { return vehicleType; }
}
