package com.infuse.credito.config.logging.messaging.kafka;

import com.infuse.credito.config.logging.messaging.dto.AppLogEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class KafkaLogPublisherTest {

    private KafkaTemplate<String, Object> kafkaTemplate;
    private KafkaLogPublisher publisher;

    private static final String TOPIC = "credito.logs";

    @BeforeEach
    void setUp() {
        kafkaTemplate = mock(KafkaTemplate.class);
        publisher = new KafkaLogPublisher(kafkaTemplate, TOPIC);
    }

    @Test
    void publish_shouldSendEventToKafkaWithCorrectTopicKeyAndPayload() {
        AppLogEvent event = mock(AppLogEvent.class);
        when(event.path()).thenReturn("/api/creditos/7891011");

        when(kafkaTemplate.send(anyString(), anyString(), any()))
                .thenReturn(CompletableFuture.completedFuture(mock(SendResult.class)));

        ArgumentCaptor<String> topicCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> keyCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<Object> valueCaptor = ArgumentCaptor.forClass(Object.class);

        publisher.publish(event);

        verify(kafkaTemplate, times(1))
                .send(topicCaptor.capture(), keyCaptor.capture(), valueCaptor.capture());

        assertEquals(TOPIC, topicCaptor.getValue());
        assertEquals("/api/creditos/7891011", keyCaptor.getValue());
        assertEquals(event, valueCaptor.getValue());

        verifyNoMoreInteractions(kafkaTemplate);
    }
}
