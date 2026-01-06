package com.smartparking.backend.model;

import com.smartparking.backend.model.ParkingPlace;
import com.smartparking.backend.model.VehicleType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "parking_slots")
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parking_place_id", nullable = false)
    private ParkingPlace parkingPlace;

    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

    private boolean available = true;
}
