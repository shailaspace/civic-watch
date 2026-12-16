
package com.civicwatch.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "damage_reports")
public class DamageReportEntity {

    @Id
    private String id;

    private String namaPelapor;
    private String namaFasilitas;
    private String lokasi;
    private String jenisFasilitas;

    @Column(length = 1000)
    private String deskripsi;

    private int tingkatKerusakan;
    private String status;
    private LocalDateTime tanggalLaporan;

    public DamageReportEntity() {
    }

    // Getter dan Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNamaPelapor() { return namaPelapor; }
    public void setNamaPelapor(String namaPelapor) {
        this.namaPelapor = namaPelapor;
    }

    public String getNamaFasilitas() { return namaFasilitas; }
    public void setNamaFasilitas(String namaFasilitas) {
        this.namaFasilitas = namaFasilitas;
    }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getJenisFasilitas() { return jenisFasilitas; }
    public void setJenisFasilitas(String jenisFasilitas) {
        this.jenisFasilitas = jenisFasilitas;
    }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public int getTingkatKerusakan() { return tingkatKerusakan; }
    public void setTingkatKerusakan(int tingkatKerusakan) {
        this.tingkatKerusakan = tingkatKerusakan;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getTanggalLaporan() {
        return tanggalLaporan;
    }

    public void setTanggalLaporan(LocalDateTime tanggalLaporan) {
        this.tanggalLaporan = tanggalLaporan;
    }
}
