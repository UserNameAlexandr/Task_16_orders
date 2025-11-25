package org.example.orders;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;
import java.util.Map;


@Configuration
public class KafkaConfig {

    private final int NUM_PARTITIONS = 3;

    @Bean
    public KafkaAdmin kafkaAdmin() {
        Map<String, Object> configs = new HashMap<>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        return new KafkaAdmin(configs);
    }

    @Bean
    public NewTopic newOrdersTopic() {
        return new NewTopic("new_orders", NUM_PARTITIONS, (short) 1);
    }

    @Bean
    public NewTopic payedOrdersTopic() {
        return new NewTopic("payed_orders", NUM_PARTITIONS, (short) 1);
    }

    @Bean
    public NewTopic sentOrdersTopic() {
        return new NewTopic("sent_orders", NUM_PARTITIONS, (short) 1);
    }


}

