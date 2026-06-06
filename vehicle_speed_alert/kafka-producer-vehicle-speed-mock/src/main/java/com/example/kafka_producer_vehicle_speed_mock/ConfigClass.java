package com.example.kafka_producer_vehicle_speed_mock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@Configuration
public class ConfigClass {

    @Bean
    public KafkaTemplate<String, VehicleSpeed> kafkaTemplate(
            ProducerFactory<String, VehicleSpeed> producerFactory) {

        return new KafkaTemplate<>(producerFactory);
    }
}
