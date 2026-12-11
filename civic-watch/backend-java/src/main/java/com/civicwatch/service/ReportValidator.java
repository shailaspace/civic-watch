package com.civicwatch.service;

import org.springframework.stereotype.Component;

import com.civicwatch.model.DamageReport;

@Component
public class ReportValidator implements ReportValidation {

    @Override
    public void validate(DamageReport report) {
        if (report == null) {
            throw new IllegalArgumentException(
                    "Data laporan tidak boleh kosong.");
        }

        if (report.getDeskripsi() == null
                || report.getDeskripsi().isBlank()) {
            throw new IllegalArgumentException(
                    "Deskripsi laporan wajib diisi.");
        }
    }
}