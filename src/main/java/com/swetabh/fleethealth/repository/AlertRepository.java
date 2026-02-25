package com.swetabh.fleethealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swetabh.fleethealth.model.Alert;

public interface AlertRepository extends JpaRepository<Alert, Long> {
}