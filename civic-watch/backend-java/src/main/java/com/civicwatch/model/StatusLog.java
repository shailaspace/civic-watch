package com.civicwatch.model;

import java.time.LocalDateTime;

public class StatusLog {
    private final String status;
    private final String keterangan;
    private final LocalDateTime waktu;

    public StatusLog(String status, String keterangan) {
        this.status = status;
        this.keterangan = keterangan;
        this.waktu = LocalDateTime.now();
    }

    public String getStatus() {
        return status;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public LocalDateTime getWaktu() {
        return waktu;
    }
}