package com.example.kafka_producer_vehicle_speed_mock;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleSpeed {

    private String id;

    private String vehicleNumber;

    private String owner;

    private double speed;

    private String time;
}