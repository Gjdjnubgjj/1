package org.example.demotask1.controller;


import jakarta.validation.Valid;
import org.example.demotask1.dto.UAVDto;
import org.example.demotask1.service.UAVService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/drone/")
public class UAVController {

    @Autowired
    private UAVService droneService;

    @PostMapping("send-info")
    public ResponseEntity<String> receiveDroneData(@Valid @RequestBody UAVDto uavDto) {
        droneService.sendToKafka(uavDto);
        return ResponseEntity.ok("Data received and sent to Kafka");
    }


}

