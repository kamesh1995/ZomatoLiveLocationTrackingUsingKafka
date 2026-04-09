package com.deliveryboy.deliveryboy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static com.deliveryboy.deliveryboy.config.AppConstants.TOPIC_NAME;

@Service
public class KafkaService {

    @Autowired
    KafkaTemplate<String, String> kafkaTemplate;

    public boolean updateLocation(String message) {
        kafkaTemplate.send(TOPIC_NAME, message);
        System.out.println("Message sent to Kafka topic: " + message);
        return true;

    }


}
