package com.civicwatch.service;

import java.util.ArrayList;
import java.util.List;

import com.civicwatch.model.DamageReport;

public class ReportService {

    private final List<DamageReport> reports = new ArrayList<>();

    public void addReport(DamageReport report) {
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