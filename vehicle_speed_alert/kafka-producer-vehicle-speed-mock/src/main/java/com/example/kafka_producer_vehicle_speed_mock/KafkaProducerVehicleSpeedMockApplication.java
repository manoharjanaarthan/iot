package com.example.kafka_producer_vehicle_speed_mock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class KafkaProducerVehicleSpeedMockApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaProducerVehicleSpeedMockApplication.class, args);
	}

}
