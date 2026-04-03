package com.kafka.poc.Producer.service;

import com.kafka.poc.Producer.model.DriverLocation;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class KafkaService {

  private final KafkaTemplate<String, DriverLocation> kafkaTemplate;

  public void updateLocation(DriverLocation location) {
    kafkaTemplate.send("location-update-topic", location);
  }
}
