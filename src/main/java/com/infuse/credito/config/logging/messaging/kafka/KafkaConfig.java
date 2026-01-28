package com.infuse.credito.config.logging.messaging.kafka;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic creditoConsultaTopic() {
        return TopicBuilder.name("credito.consulta.realizada")
                           .partitions(1)
                           .replicas(1)
                           .build();
    }
}
