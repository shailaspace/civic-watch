package com.civicwatch.model;

public class Facility {
    private final String id;
    private String nama;
    private String lokasi;
    private String jenis;

    public Facility(String id, String nama, String lokasi, String jenis) {
        this.id = id;
        this.nama = nama;
        this.lokasi = lokasi;
        this.jenis = jenis;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getJenis() {
        return jenis;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
}