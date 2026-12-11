package com.civicwatch.controller;

public class CreateReportRequest {
    private String namaPelapor;
    private String namaFasilitas;
    private String lokasi;
    private String jenisFasilitas;
    private String deskripsi;
    private int tingkatKerusakan;

     public String getNamaPelapor() {
        return namaPelapor;
    }

    public String getNamaFasilitas() {
        return namaFasilitas;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getJenisFasilitas() {
        return jenisFasilitas;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public int getTingkatKerusakan() {
        return tingkatKerusakan;
    }

    public void setNamaPelapor(String namaPelapor) {
        this.namaPelapor = namaPelapor;
    }

    public void setNamaFasilitas(String namaFasilitas) {
        this.namaFasilitas = namaFasilitas;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void setJenisFasilitas(String jenisFasilitas) {
        this.jenisFasilitas = jenisFasilitas;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public void setTingkatKerusakan(int tingkatKerusakan) {
        this.tingkatKerusakan = tingkatKerusakan;
    }
}
