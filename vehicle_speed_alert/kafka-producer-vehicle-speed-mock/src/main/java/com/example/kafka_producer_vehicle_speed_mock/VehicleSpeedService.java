package com.example.kafka_producer_vehicle_speed_mock;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class VehicleSpeedService {

    private final KafkaTemplate<String, VehicleSpeed> kafkaTemplate;

    private final Random random = new Random();

    private final List<String> firstNames =
            List.of(
                    "James",
                    "John",
                    "Louis",
                    "Robert",
                    "William",
                    "David");

    private final List<String> lastNames =
            List.of(
                    "Anderson",
                    "Brown",
                    "Wilson",
                    "Taylor",
                    "Thomas",
                    "Martin");

    @Scheduled(fixedRate = 10000)
    public void publish() {

        VehicleSpeed vehicle = VehicleSpeed.builder()
                .id(randomId())
                .vehicleNumber(vehicleNumber())
                .owner(owner())
                .speed(speed())
                .time(LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                .build();

        kafkaTemplate.send(
                "vehicle_speed",
                vehicle.getId(),
                vehicle);
    }

    private String randomId() {

        String chars =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        StringBuilder sb =
                new StringBuilder();

        for(int i=0;i<8;i++) {
            sb.append(
                    chars.charAt(
                            random.nextInt(chars.length())));
        }

        return sb.toString();
    }

    private String vehicleNumber() {

        return String.format(
                "TN%02d%s%s%04d",
                random.nextInt(99) + 1,
                randomAlpha(),
                randomAlpha(),
                random.nextInt(9999) + 1);
    }

    private String randomAlpha() {
        return String.valueOf(
                (char)('A' + random.nextInt(26)));
    }

    private String owner() {
        return firstNames.get(
                random.nextInt(firstNames.size()))
                + " "
                + lastNames.get(
                random.nextInt(lastNames.size()));
    }

    private double speed() {

        return 10 +
                random.nextDouble() * 190;
    }
}