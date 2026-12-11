package com.civicwatch.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.civicwatch.model.DamageReport;
import com.civicwatch.service.ReportService;
import com.civicwatch.service.ReportValidator;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController() {
        this.reportService = new ReportService(new ReportValidator());
    }

    @GetMapping
    public List<DamageReport> getAllReports() {
        return reportService.getAllReports();
    }
}