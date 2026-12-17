
package com.civicwatch.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.civicwatch.entity.DamageReportEntity;
import com.civicwatch.model.DamageReport;
import com.civicwatch.model.Facility;
import com.civicwatch.model.Reporter;
import com.civicwatch.service.ReportService;

@CrossOrigin(origins = {
    "http://localhost:5173",
    "https://civic-watch-psi.vercel.app"
})
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping
    public List<DamageReportEntity> getAllReports() {
        return reportService.getAllReports();
    }

    @PostMapping
    public DamageReportEntity createReport(
            @RequestBody CreateReportRequest request) {

        Reporter reporter = new Reporter(
                "R001",
                request.getNamaPelapor(),
                "pelapor@lapor.com",
                "pelapor123"
        );

        Facility facility = new Facility(
                "F001",
                request.getNamaFasilitas(),
                request.getLokasi(),
                request.getJenisFasilitas()
        );

        DamageReport report = new DamageReport(
                "L" + (reportService.getAllReports().size() + 1),
                reporter,
                facility,
                request.getDeskripsi(),
                request.getTingkatKerusakan()
        );

        try {
            reportService.addReport(report);

            return reportService.findReportById(report.getId());

        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    e.getMessage()
            );
        }
    }

    @PatchMapping("/{id}/status")
    public DamageReportEntity updateStatus(
        @PathVariable String id,
        @RequestBody UpdateStatusRequest request) {

    try {
        return reportService.updateStatus(id, request.getStatus());
    } catch (IllegalArgumentException e) {
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                e.getMessage()
        );
    }
}
}
