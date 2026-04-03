package com.kafka.poc.Consumer.service;

import com.kafka.poc.Consumer.model.DriverLocation;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaListenerService {

  @KafkaListener(topics = "location-update-topic", groupId = "group-1")
  public void consume(DriverLocation location) {
    System.out.println("Received: " + location);
    process(location);
  }

  @KafkaListener(topics = "location-update-topic", groupId = "group-2")
  public void analytics(DriverLocation location) {
    System.out.println("Analytics processing: " + location);
  }

  private void process(DriverLocation location) {
    System.out.println("Processing location for driver: " + location.getDriverId());
  }
}
