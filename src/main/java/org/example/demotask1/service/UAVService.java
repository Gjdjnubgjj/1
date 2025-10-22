package org.example.demotask1.service;



import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.demotask1.dto.UAVDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UAVService {
    private static final String TOPIC = "drone-topic";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    @Autowired
    private ObjectMapper objectMapper;

    public void sendToKafka(UAVDto uavDto) {
        try {
            kafkaTemplate.send(TOPIC, objectMapper.writeValueAsString(uavDto));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize Drone to JSON", e);
        }
    }
}