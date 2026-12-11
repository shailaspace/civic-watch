package com.civicwatch;

import com.civicwatch.model.DamageReport;
import com.civicwatch.model.Facility;
import com.civicwatch.model.Reporter;
import com.civicwatch.model.User;
import com.civicwatch.service.AuthService;
import com.civicwatch.service.ReportManagementService;
import com.civicwatch.service.ReportService;
import com.civicwatch.service.ReportValidator;
public class App {

    public static void main(String[] args) {

        try {
            // Pengujian login
            AuthService authService = new AuthService();

            User user = authService.login(
                    "pelapor@lapor.com", "pelapor123");

            System.out.println("Login berhasil!");
            System.out.println("Nama: " + user.getNama());
            System.out.println("Role: " + user.getRole());
            User admin = new AuthService().login(
            "admin@lapor.com", "admin123");

System.out.println("Role Admin: " + admin.getRole());

            // Pengujian laporan
            Reporter reporter = (Reporter) user;

            Facility facility = new Facility(
                    "F001",
                    "Lampu Jalan",
                    "Jl. Merdeka",
                    "Penerangan Jalan");

            DamageReport report = new DamageReport(
                    "L001",
                    reporter,
                    facility,
                    "Lampu jalan mati",
                    5);

            ReportService reportService =
                            new ReportService(new ReportValidator());
            reportService.addReport(report);
            //validasi laporan dilakukan oleh reportvalidator yap
            DamageReport report2 = new DamageReport(
                "L002",
                reporter,
                facility,
                "Tempat sampah rusak",
                3);

            reportService.addReport(report2);

            System.out.println("Total laporan: " + reportService.getAllReports().size());

            System.out.println("\nLaporan berhasil dibuat!");
            System.out.println("ID: " + report.getId());
            System.out.println("Fasilitas: " + facility.getNama());
            System.out.println("Prioritas: "
                    + report.calculatePriority());

            // Pengujian perubahan status
            ReportManagementService managementService =
                    new ReportManagementService(reportService);

            managementService.changeStatus(
                    "L001", "Diproses", "Laporan sedang diperbaiki.");

            System.out.println("Status: " + report.getStatus());

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}