package com.codigofacilito.catalog.infrastructure.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * Kafka configuration for CatalogService.
 *
 * Declares the topics this service owns as a producer.
 * Spring Kafka creates them on startup if they don't exist yet
 * (as a fallback to the kafka-init container in docker-compose).
 *
 * Fuente: Spring Kafka Reference Documentation.
 *         docs.spring.io/spring-kafka/docs/current/reference/html/
 */
@Configuration
public class KafkaConfig {

    /**
     * Topic: inventory.reserved
     * Published when stock is successfully reserved for an order.
     * Partition key: orderId
     */
    @Bean
    public NewTopic inventoryReservedTopic() {
        return TopicBuilder.name("inventory.reserved")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
