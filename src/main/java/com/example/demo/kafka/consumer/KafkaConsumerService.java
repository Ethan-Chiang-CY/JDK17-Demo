package com.example.demo.kafka.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static com.example.demo.kafka.config.KafkaTopicConfig.TOPIC_NAME;

@Component
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = TOPIC_NAME, groupId = "my-consumer-group")
    public void listen(String message) {
        log.debug("Received message: {}", message);
    }
}
