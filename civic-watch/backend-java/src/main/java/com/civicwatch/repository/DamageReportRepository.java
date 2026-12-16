package com.civicwatch.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.civicwatch.entity.DamageReportEntity;

public interface DamageReportRepository
        extends JpaRepository<DamageReportEntity, String> {
}