
package com.civicwatch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.civicwatch.entity.DamageReportEntity;
import com.civicwatch.model.DamageReport;
import com.civicwatch.repository.DamageReportRepository;

@Service
public class ReportService {

    private final ReportValidation validator;
    private final DamageReportRepository repository;

    public ReportService(
            ReportValidation validator,
            DamageReportRepository repository) {
        this.validator = validator;
        this.repository = repository;
    }

    public void addReport(DamageReport report) {
        validator.validate(report);

        DamageReportEntity entity = new DamageReportEntity();
        entity.setId(report.getId());
        entity.setNamaPelapor(report.getReporter().getNama());
        entity.setNamaFasilitas(report.getFacility().getNama());
        entity.setLokasi(report.getFacility().getLokasi());
        entity.setJenisFasilitas(report.getFacility().getJenis());
        entity.setDeskripsi(report.getDeskripsi());
        entity.setTingkatKerusakan(report.getTingkatKerusakan());
        entity.setStatus(report.getStatus());
        entity.setTanggalLaporan(report.getTanggalLaporan());

        repository.save(entity);
    }

    public List<DamageReportEntity> getAllReports() {
        return repository.findAll();
    }

    public DamageReportEntity findReportById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void updateStatus(String id, String status) {
        DamageReportEntity report = findReportById(id);

        if (report == null) {
            throw new IllegalArgumentException("Laporan tidak ditemukan.");
        }

        report.setStatus(status);
        repository.save(report);
    }
}
