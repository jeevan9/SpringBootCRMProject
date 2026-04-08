package com.crm.sales.lead.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic leadConversionTopic() {
        return new NewTopic("lead-conversion-topic", 1, (short) 1);
    }
}
