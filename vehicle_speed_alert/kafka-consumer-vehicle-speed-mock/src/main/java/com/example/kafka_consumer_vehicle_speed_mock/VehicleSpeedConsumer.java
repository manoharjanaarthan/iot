package com.example.kafka_consumer_vehicle_speed_mock;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleSpeedConsumer {

    private final ArduinoService arduinoService;
    private final ObjectMapper mapper =
            new ObjectMapper();

    @KafkaListener(
            topics = "vehicle_speed",
            groupId = "speed-monitor")
    public void consume(
            String message) throws JsonProcessingException {
        VehicleSpeed vehicle =
                mapper.readValue(
                        message,
                        VehicleSpeed.class);

        System.out.println(vehicle);
        if(vehicle.getSpeed() > 100) {

            System.out.println(
                    vehicle.getOwner()
                            + " exceeded maximum speed of 100 km/h at "
                            + vehicle.getTime()
                            + ". His/Her vehicle of "
                            + vehicle.getVehicleNumber()
                            + " is subjected to pay a penalty of 1000 INR.");

            arduinoService.triggerAlert();
        }
    }
}