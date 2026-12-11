package com.civicwatch.model;

import java.time.LocalDateTime;

public class DamageReport implements Prioritizable {

    private final String id;
    private final Reporter reporter;
    private final Facility facility;
    private final String deskripsi;
    private final int tingkatKerusakan;
    private String status;
    private final LocalDateTime tanggalLaporan;

    public DamageReport(String id, Reporter reporter,
            Facility facility, String deskripsi, int tingkatKerusakan) {

        if (tingkatKerusakan < 1 || tingkatKerusakan > 5) {
            throw new IllegalArgumentException(
                    "Tingkat kerusakan harus antara 1 sampai 5.");
        }

        this.id = id;
        this.reporter = reporter;
        this.facility = facility;
        this.deskripsi = deskripsi;
        this.tingkatKerusakan = tingkatKerusakan;
        this.status = "Menunggu";
        this.tanggalLaporan = LocalDateTime.now();
    }

    @Override
    public int calculatePriority() {
        return tingkatKerusakan * 20;
    }

    public String getId() {
        return id;
    }

    public Reporter getReporter() {
        return reporter;
    }

    public Facility getFacility() {
        return facility;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public int getTingkatKerusakan() {
        return tingkatKerusakan;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTanggalLaporan() {
        return tanggalLaporan;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}