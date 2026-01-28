package com.infuse.credito.config.logging.messaging.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KafkaConfigTest {

    @Test
    void creditoConsultaTopic_shouldCreateTopicWithCorrectConfiguration() {
        KafkaConfig config = new KafkaConfig();

        NewTopic topic = config.creditoConsultaTopic();

        assertNotNull(topic);
        assertEquals("credito.consulta.realizada", topic.name());
        assertEquals(1, topic.numPartitions());
        assertEquals(1, topic.replicationFactor());
    }
}
