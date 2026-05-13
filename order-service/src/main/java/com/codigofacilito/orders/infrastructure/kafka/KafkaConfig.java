package com.codigofacilito.orders.infrastructure.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * Kafka configuration for OrderService.
 * <p>
 * Declares the topics this service produces to and consumes from.
 * Spring Kafka creates them on startup if they don't exist yet
 * (as a fallback to the kafka-init container in docker-compose).
 * <p>
 * Topics produced:  order.placed
 * Topics consumed:  payment.failed (compensation), payment.approved
 * <p>
 * Fuente: Spring Kafka Reference Documentation.
 * docs.spring.io/spring-kafka/docs/current/reference/html/
 */
@Configuration
public class KafkaConfig {

    /**
     * order.placed — published when a new order is created and confirmed.
     */
    @Bean
    public NewTopic orderPlacedTopic() {
        return TopicBuilder.name("order.placed")
                .partitions(3)
                .replicas(1)
                .build();
    }

    /**
     * payment.approved — consumed to confirm the order after payment succeeds.
     */
    @Bean
    public NewTopic paymentApprovedTopic() {
        return TopicBuilder.name("payment.approved")
                .partitions(3)
                .replicas(1)
                .build();
    }

    /**
     * payment.failed — consumed to cancel the order (Saga compensation).
     */
    @Bean
    public NewTopic paymentFailedTopic() {
        return TopicBuilder.name("payment.failed")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
