package com.civicwatch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.civicwatch.model.DamageReport;

@Service
public class ReportService {
    private final ReportValidation validator;

    public ReportService(ReportValidation validator) {
        this.validator = validator;
    }
    private final List<DamageReport> reports = new ArrayList<>();

    public void addReport(DamageReport report) {
        validator.validate(report);
        reports.add(report);
    }

    public List<DamageReport> getAllReports() {
        return new ArrayList<>(reports);
    }

    public DamageReport findReportById(String id) {
        for (DamageReport report : reports) {
            if (report.getId().equals(id)) {
                return report;
            }
        }
        return null;
    }

    public void updateStatus(String id, String status) {
        DamageReport report = findReportById(id);

        if (report == null) {
            throw new IllegalArgumentException("Laporan tidak ditemukan.");
        }

        report.setStatus(status);
    }
}