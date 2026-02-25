package com.swetabh.fleethealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swetabh.fleethealth.model.SensorReading;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {
}
