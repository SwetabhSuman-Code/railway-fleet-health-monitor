package com.swetabh.fleethealth.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double temperature;
    private double vibration;
    private double voltage;

    private LocalDateTime timestamp;

    @ManyToOne
    private Engine engine;

    // Getters and Setters
    public Long getId() { return id; }

    public double getTemperature() { return temperature; }

    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getVibration() { return vibration; }

    public void setVibration(double vibration) { this.vibration = vibration; }

    public double getVoltage() { return voltage; }

    public void setVoltage(double voltage) { this.voltage = voltage; }

    public LocalDateTime getTimestamp() { return timestamp; }

    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Engine getEngine() { return engine; }

    public void setEngine(Engine engine) { this.engine = engine; }
}
