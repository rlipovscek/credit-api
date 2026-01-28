package com.infuse.credito.config.logging.messaging.kafka;

import com.infuse.credito.config.logging.messaging.dto.AppLogEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaLogPublisher {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public KafkaLogPublisher(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.events.logs-topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publish(AppLogEvent event) {
        kafkaTemplate.send(topic, event.path(), event);
    }
}
