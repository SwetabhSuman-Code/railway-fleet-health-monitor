package com.swetabh.fleethealth.service;

import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public int calculateHealth(double temperature, double vibration, double voltage) {

        int score = 100;

        if (temperature > 90) {
            score -= 30;
        }

        if (vibration > 50) {
            score -= 30;
        }

        if (voltage < 200 || voltage > 250) {
            score -= 20;
        }

        return Math.max(score, 0);
    }

    public boolean isCritical(double temperature, double vibration) {
        return temperature > 100 || vibration > 70;
    }
}
