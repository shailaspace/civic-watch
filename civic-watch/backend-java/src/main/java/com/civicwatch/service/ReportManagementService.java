package com.civicwatch.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.civicwatch.model.DamageReport;
import com.civicwatch.model.StatusLog;

public class ReportManagementService {

    private final ReportService reportService;
    private final Map<String, List<StatusLog>> statusHistory = new HashMap<>();

    public ReportManagementService(ReportService reportService) {
        this.reportService = reportService;
    }

    public void changeStatus(String reportId, String status, String keterangan) {
        DamageReport report = reportService.findReportById(reportId);

        if (report == null) {
            throw new IllegalArgumentException("Laporan tidak ditemukan.");
        }

        reportService.updateStatus(reportId, status);

        StatusLog log = new StatusLog(status, keterangan);

        statusHistory
                .computeIfAbsent(reportId, key -> new ArrayList<>())
                .add(log);
    }

    public List<StatusLog> getStatusHistory(String reportId) {
        return new ArrayList<>(
                statusHistory.getOrDefault(reportId, new ArrayList<>()));
    }
}