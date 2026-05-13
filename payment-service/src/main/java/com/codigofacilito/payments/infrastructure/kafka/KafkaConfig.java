package com.codigofacilito.payments.infrastructure.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * Kafka configuration for PaymentService.
 *
 * Topics consumidos:  order.placed
 * Topics producidos:  payment.approved, payment.failed
 */
@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic paymentApprovedTopic() {
        return TopicBuilder.name("payment.approved")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic paymentFailedTopic() {
        return TopicBuilder.name("payment.failed")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
