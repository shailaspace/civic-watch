import java.util.ArrayList;
import java.util.List;

public class ReportModel {

    public static class StatusLog {
        public final String status;
        public final String timestamp;
        public final String actor;
        public final String note;

        public StatusLog(String status, String timestamp, String actor, String note) {
            this.status = status;
            this.timestamp = timestamp;
            this.actor = actor;
            this.note = note;
        }
    }

    public static class DamageReport {
        public final String id;
        public final String title;
        public final String category;
        public final String location;
        public final String dateSubmitted;
        public String status;
        public final String description;
        public final String reporterName;
        public final String reporterPhone;
        public int damageLevel;
        public int userImpact;
        public int urgencyLevel;
        public int priorityScore;
        public String assessmentNote;
        public final List<StatusLog> history = new ArrayList<>();

        public DamageReport(
                String id,
                String title,
                String category,
                String location,
                String dateSubmitted,
                String status,
                String description,
                String reporterName,
                String reporterPhone,
                int damageLevel,
                int userImpact,
                int urgencyLevel,
                String assessmentNote
        ) {
            this.id = id;
            this.title = title;
            this.category = category;
            this.location = location;
            this.dateSubmitted = dateSubmitted;
            this.status = status;
            this.description = description;
            this.reporterName = reporterName;
            this.reporterPhone = reporterPhone;
            this.damageLevel = damageLevel;
            this.userImpact = userImpact;
            this.urgencyLevel = urgencyLevel;
            this.assessmentNote = assessmentNote;
            recalculatePriorityScore();
        }

        public void recalculatePriorityScore() {
            int total = damageLevel + userImpact + urgencyLevel;
            this.priorityScore = (int) Math.round((total / 15.0) * 100.0);
        }

        public String getPriorityLabel() {
            if (priorityScore >= 80) return "Tinggi";
            if (priorityScore >= 50) return "Sedang";
            return "Rendah";
        }
    }

    public final String adminName = "Nama Admin";
    public final List<DamageReport> reports = new ArrayList<>();

    public final String[] months = {"Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov"};
    public final int[] monthlyCounts = {1, 0, 0, 0, 0, 0, 1, 1, 2, 3, 4};

    public final String[] categories = {"Fasilitas Umum", "Bangunan", "Penerangan", "Air"};
    public final int[] categoryCounts = {6, 3, 2, 1};

    public int totalReportsCount = 12;
    public int completedCount = 8;
    public int inProgressCount = 3;
    public int waitingCount = 1;

    public int highPrioritySummary = 3;
    public int mediumPrioritySummary = 5;
    public int lowPrioritySummary = 4;

    public ReportModel() {
        seedData();
    }

    private void seedData() {
        DamageReport jalanBerlubang = new DamageReport(
                "#LPR-0021",
                "Jalan Berlubang",
                "Fasilitas Umum",
                "Jl. Merdeka No. 12",
                "21 Nov 2026",
                "Selesai",
                "Terdapat lubang besar di badan jalan yang membahayakan pengendara, terutama saat malam hari dan ketika hujan.",
                "Nama Pelapor",
                "0812-3456-7890",
                5, 5, 4,
                "Lubang besar membahayakan pengendara. Perlu penanganan segera."
        );
        jalanBerlubang.history.add(new StatusLog(
                "Selesai", "24 Nov 2026, 16:05", adminName,
                "Perbaikan jalan telah selesai dan fasilitas dapat digunakan kembali."));
        jalanBerlubang.history.add(new StatusLog(
                "Dalam Pengerjaan", "22 Nov 2026, 13:40", adminName,
                "Laporan telah diverifikasi. Petugas mulai melakukan perbaikan jalan."));
        jalanBerlubang.history.add(new StatusLog(
                "Menunggu Verifikasi", "21 Nov 2026, 09:12", "Nama Pelapor",
                "Laporan kerusakan berhasil dikirim dan menunggu verifikasi admin."));

        DamageReport plafonBocor = new DamageReport(
                "#LPR-0022",
                "Plafon Bocor",
                "Bangunan",
                "Jl. Rusak, Bangsal",
                "21 Jan 2026",
                "Diproses",
                "Air hujan merembes melalui atap dan menyebabkan plafon rusak.",
                "Nama Pelapor",
                "0812-3456-7890",
                4, 4, 4,
                "Perlu perbaikan atap dan penggantian plafon."
        );
        plafonBocor.history.add(new StatusLog("Diproses", "22 Jan 2026, 10:15", adminName,
                "Laporan telah diverifikasi. Petugas sedang menangani kebocoran."));
        plafonBocor.history.add(new StatusLog("Menunggu Verifikasi", "21 Jan 2026, 08:30", "Nama Pelapor",
                "Laporan kerusakan berhasil dikirim."));

        DamageReport lampuJalan = new DamageReport(
                "#LPR-0020",
                "Lampu Jalan Mati",
                "Penerangan",
                "Jl. Sudirman",
                "12 Nov 2026",
                "Menunggu",
                "Lampu penerangan jalan mati di sepanjang ruas Jl. Sudirman.",
                "Nama Pelapor",
                "0812-3456-7890",
                3, 3, 3,
                "Laporan telah diverifikasi. Petugas akan memeriksa lampu di lokasi."
        );
        lampuJalan.history.add(new StatusLog("Menunggu Verifikasi", "12 Nov 2026, 19:05", "Nama Pelapor",
                "Laporan kerusakan berhasil dikirim dan menunggu verifikasi admin."));

        DamageReport pipaAir = new DamageReport(
                "#LPR-0019",
                "Pipa Air Pecah",
                "Air",
                "Taman Kota",
                "03 Nov 2026",
                "Selesai",
                "Pipa distribusi air bersih pecah di area Taman Kota.",
                "Nama Pelapor",
                "0812-3456-7890",
                3, 4, 3,
                "Pipa telah diganti dan aliran air kembali normal."
        );
        pipaAir.history.add(new StatusLog("Selesai", "04 Nov 2026, 14:20", adminName,
                "Perbaikan pipa air selesai dilakukan."));
        pipaAir.history.add(new StatusLog("Menunggu Verifikasi", "03 Nov 2026, 10:00", "Nama Pelapor",
                "Laporan kerusakan berhasil dikirim."));

        DamageReport pagarRoboh = new DamageReport(
                "#LPR-0018",
                "Pagar Roboh",
                "Fasilitas Umum",
                "Jl. Melati 5",
                "28 Okt 2026",
                "Diproses",
                "Pagar pembatas fasilitas umum roboh dan menutup sebagian trotoar.",
                "Nama Pelapor",
                "0812-3456-7890",
                5, 4, 4,
                "Perlu segera diperbaiki demi keselamatan pejalan kaki."
        );
        pagarRoboh.history.add(new StatusLog("Diproses", "29 Okt 2026, 09:30", adminName,
                "Petugas sedang melakukan perbaikan pagar."));
        pagarRoboh.history.add(new StatusLog("Menunggu Verifikasi", "28 Okt 2026, 15:10", "Nama Pelapor",
                "Laporan kerusakan berhasil dikirim."));

        reports.add(jalanBerlubang);
        reports.add(plafonBocor);
        reports.add(lampuJalan);
        reports.add(pipaAir);
        reports.add(pagarRoboh);
    }

    public DamageReport findById(String id) {
        for (DamageReport r : reports) {
            if (r.id.equalsIgnoreCase(id)) return r;
        }
        return reports.isEmpty() ? null : reports.get(0);
    }

    public void updateReportStatus(DamageReport report, String newStatus, String dateStr, String note) {
        report.status = newStatus;
        report.history.add(0, new StatusLog(
                newStatus,
                dateStr + ", 12:00",
                adminName,
                note.isBlank() ? "Status laporan diperbarui menjadi " + newStatus + "." : note
        ));
    }
}