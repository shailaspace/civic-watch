
package com.civicwatch.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.civicwatch.entity.DamageReportEntity;
import com.civicwatch.model.StatusLog;

@Service
public class ReportManagementService {

    private final ReportService reportService;
    private final Map<String, List<StatusLog>> statusHistory = new HashMap<>();

    public ReportManagementService(ReportService reportService) {
        this.reportService = reportService;
    }

    public void changeStatus(
            String reportId, String status, String keterangan) {

        DamageReportEntity report =
                reportService.findReportById(reportId);

        if (report == null) {
            throw new IllegalArgumentException(
                    "Laporan tidak ditemukan.");
        }

        reportService.updateStatus(reportId, status);

        StatusLog log = new StatusLog(status, keterangan);

        statusHistory
                .computeIfAbsent(reportId, key -> new ArrayList<>())
                .add(log);
    }

    public List<StatusLog> getStatusHistory(String reportId) {
        return new ArrayList<>(
                statusHistory.getOrDefault(
                        reportId, new ArrayList<>()));
    }
}
