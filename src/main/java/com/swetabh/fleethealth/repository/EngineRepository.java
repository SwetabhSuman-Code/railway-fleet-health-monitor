package com.swetabh.fleethealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swetabh.fleethealth.model.Engine;

public interface EngineRepository extends JpaRepository<Engine, Long> {
}