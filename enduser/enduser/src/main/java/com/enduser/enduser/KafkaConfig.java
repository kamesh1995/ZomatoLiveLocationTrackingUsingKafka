package com.enduser.enduser;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

import static com.enduser.enduser.AppConstants.KAFKA_GROUP_ID;
import static com.enduser.enduser.AppConstants.KAFKA_TOPIC;

@Configuration
public class KafkaConfig {

    @KafkaListener(topics = KAFKA_TOPIC, groupId = KAFKA_GROUP_ID)
    public void updatedLocation(String message){

        System.out.println("Received message"+" "+message);
    }
}
