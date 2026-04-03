package com.kafka.poc.Producer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

  private final String LOCATION_TOPIC_NAME = "location-update-topic";

  @Bean
  public NewTopic topic() {
    return TopicBuilder.name(LOCATION_TOPIC_NAME).build();
  }
}
