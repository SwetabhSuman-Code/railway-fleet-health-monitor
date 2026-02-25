package com.swetabh.fleethealth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.swetabh.fleethealth.service.HealthService;

@RestController
@RequestMapping("/sensor")
public class SensorController {

    @Autowired
    private HealthService healthService;

    @GetMapping("/health")
    public String checkHealth(@RequestParam double temperature,
                              @RequestParam double vibration,
                              @RequestParam double voltage) {

        int healthScore = healthService.calculateHealth(temperature, vibration, voltage);

        return "Engine Health Score: " + healthScore;
    }
}
