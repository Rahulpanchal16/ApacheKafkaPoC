package com.kafka.poc.Producer.controller;

import com.kafka.poc.Producer.model.DriverLocation;
import com.kafka.poc.Producer.service.KafkaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/location")
@RequiredArgsConstructor
public class LocationUpdateController {

  private final KafkaService kafkaService;

  @PostMapping("/update")
  public ResponseEntity<?> updateLocation() {
    DriverLocation location = generateRandomLocation();
    kafkaService.updateLocation(location);
    return ResponseEntity.ok("Location updated");
  }

  private DriverLocation generateRandomLocation() {
    return new DriverLocation(
      "driver-" + (int) (Math.random() * 10),
      Math.random() * 90,
      Math.random() * 180,
      System.currentTimeMillis()
    );
  }
}
