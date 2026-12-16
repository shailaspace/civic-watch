
import React, { useState, useEffect } from "react";
import {
  LayoutDashboard,
  FilePlus2,
  ClipboardList,
  UserRound,
  LogOut,
  MapPin,
  Clock,
  CheckCircle2,
  Menu,
  X
} from "lucide-react";

export default function ReporterApp({ onLogout }) {
  const [page, setPage] = useState("dashboard");
  const [mobileMenu, setMobileMenu] = useState(false);

  const navigation = [
    { id: "dashboard", label: "Dashboard", icon: LayoutDashboard },
    { id: "create", label: "Buat Laporan", icon: FilePlus2 },
    { id: "reports", label: "Laporan Saya", icon: ClipboardList },
    { id: "profile", label: "Profil", icon: UserRound },
  ];

  return (
    <div className="reporter-shell">
      <aside className={`reporter-sidebar ${mobileMenu ? "open" : ""}`}>
        <div className="reporter-brand">
          <span className="reporter-brand-icon">!</span>
          <span>LAPOR!</span>
        </div>

        <div className="reporter-menu-label">MENU UTAMA</div>

        <nav className="reporter-nav">
          {navigation.map((item) => {
            const Icon = item.icon;

            return (
              <button
                key={item.id}
                className={`reporter-nav-link ${
                  page === item.id ? "active" : ""
                }`}
                onClick={() => {
                  setPage(item.id);
                  setMobileMenu(false);
                }}
              >
                <Icon size={18} />
                <span>{item.label}</span>
              </button>
            );
          })}
        </nav>

        <button className="reporter-logout" onClick={onLogout}>
          <LogOut size={18} />
          <span>Keluar</span>
        </button>
      </aside>

      <main className="reporter-main">
        <header className="reporter-header">
          <button
            className="reporter-mobile-menu"
            onClick={() => setMobileMenu(!mobileMenu)}
          >
            {mobileMenu ? <X /> : <Menu />}
          </button>

          <div>
            <h1>
              {navigation.find((item) => item.id === page)?.label}
            </h1>
            <p>Portal Pelaporan Kerusakan Fasilitas Umum</p>
          </div>

          <div className="reporter-account">
            <div className="reporter-avatar">P</div>
            <span>Nama Pelapor</span>
          </div>
        </header>

        {page === "dashboard" && <ReporterDashboard />}
        {page === "create" && <CreateReport />}
        {page === "reports" && <MyReports />}
        {page === "profile" && <ReporterProfile />}
      </main>
    </div>
  );
}

function ReporterDashboard() {
  return (
    <div className="reporter-content">
      <section className="reporter-welcome">
        <div>
          <h2>Halo, Nama Pelapor! 👋</h2>
          <p>
            Terima kasih telah berpartisipasi menjaga fasilitas umum.
            Mari bersama menciptakan lingkungan yang lebih baik.
          </p>
        </div>

        <div className="reporter-welcome-icon">!</div>
      </section>

      <section className="reporter-stats">
        <div className="reporter-stat-card">
          <div className="reporter-stat-icon pink-bg">
            <ClipboardList />
          </div>
          <div>
            <p>Total Laporan</p>
            <h2>3</h2>
          </div>
        </div>

        <div className="reporter-stat-card">
          <div className="reporter-stat-icon green-bg">
            <CheckCircle2 />
          </div>
          <div>
            <p>Laporan Selesai</p>
            <h2>1</h2>
          </div>
        </div>

        <div className="reporter-stat-card">
          <div className="reporter-stat-icon orange-bg">
            <Clock />
          </div>
          <div>
            <p>Dalam Proses</p>
            <h2>2</h2>
          </div>
        </div>
      </section>

      <section className="reporter-panel">
        <div className="reporter-panel-heading">
          <div>
            <h3>Laporan Terbaru</h3>
            <p>Daftar laporan kerusakan yang telah kamu kirim.</p>
          </div>
        </div>

        <div className="reporter-empty">
          <ClipboardList size={35} />
          <p>Belum ada data laporan yang ditampilkan.</p>
        </div>
      </section>
    </div>
  );
}


function CreateReport() {
  const [formData, setFormData] = useState({
    namaPelapor: "",
    namaFasilitas: "",
    lokasi: "",
    jenisFasilitas: "",
    deskripsi: "",
    tingkatKerusakan: ""
  });

  function handleChange(e) {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  }

  async function handleSubmit(e) {
    e.preventDefault();

    try {
      const response = await fetch("http://localhost:8080/api/reports", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          ...formData,
          tingkatKerusakan: Number(formData.tingkatKerusakan)
        })
      });

      if (!response.ok) {
        throw new Error("Gagal mengirim laporan.");
      }

      alert("Laporan berhasil dikirim!");

      setFormData({
        namaPelapor: "",
        namaFasilitas: "",
        lokasi: "",
        jenisFasilitas: "",
        deskripsi: "",
        tingkatKerusakan: ""
      });

    } catch (error) {
      alert(error.message);
    }
  }

  return (
    <div className="reporter-content">
      <section className="reporter-panel">
        <h3>Buat Laporan Kerusakan</h3>
        <p className="reporter-description">
          Lengkapi informasi kerusakan fasilitas umum di bawah ini.
        </p>

        <form className="report-form" onSubmit={handleSubmit}>
          <label>Nama Pelapor</label>
          <input name="namaPelapor" value={formData.namaPelapor}
            onChange={handleChange} placeholder="Masukkan nama" required />

          <label>Nama Fasilitas</label>
          <input name="namaFasilitas" value={formData.namaFasilitas}
            onChange={handleChange} placeholder="Contoh: Lampu Jalan" required />

          <label>Lokasi</label>
          <input name="lokasi" value={formData.lokasi}
            onChange={handleChange} placeholder="Masukkan lokasi" required />

          <label>Jenis Fasilitas</label>
          <input name="jenisFasilitas" value={formData.jenisFasilitas}
            onChange={handleChange} placeholder="Contoh: Penerangan Jalan" required />

          <label>Deskripsi Kerusakan</label>
          <textarea name="deskripsi" value={formData.deskripsi}
            onChange={handleChange} placeholder="Jelaskan kerusakan..." required />

          <label>Tingkat Kerusakan</label>
          <select name="tingkatKerusakan" value={formData.tingkatKerusakan}
            onChange={handleChange} required>
            <option value="">Pilih tingkat kerusakan</option>
            <option value="1">1 - Sangat Ringan</option>
            <option value="2">2 - Ringan</option>
            <option value="3">3 - Sedang</option>
            <option value="4">4 - Berat</option>
            <option value="5">5 - Sangat Berat</option>
          </select>

          <button type="submit">Kirim Laporan</button>
        </form>
      </section>
    </div>
  );
}


function MyReports() {
  const [reports, setReports] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetch("http://localhost:8080/api/reports")
      .then((response) => {
        if (!response.ok) {
          throw new Error("Gagal mengambil data laporan.");
        }
        return response.json();
      })
      .then((data) => {
        setReports(data);
      })
      .catch((error) => {
        console.error(error);
      })
      .finally(() => {
        setLoading(false);
      });
  }, []);

  return (
    <div className="reporter-content">
      <section className="reporter-panel">
        <h3>Laporan Saya</h3>
        <p className="reporter-description">
          Pantau status laporan kerusakan yang telah kamu kirim.
        </p>

        {loading ? (
          <p>Memuat laporan...</p>
        ) : reports.length === 0 ? (
          <div className="reporter-empty">
            <ClipboardList size={35} />
            <p>Belum ada laporan.</p>
          </div>
        ) : (
          reports.map((report) => (
            <div className="reporter-stat-card" key={report.id}>
              <div>
                <h3>{report.facility.nama}</h3>
                <p>{report.facility.lokasi}</p>
                <p>{report.deskripsi}</p>
                <p>Tingkat kerusakan: {report.tingkatKerusakan}</p>
                <p>Status: {report.status}</p>
                <small>ID: {report.id}</small>
              </div>
            </div>
          ))
        )}
      </section>
    </div>
  );
}


function ReporterProfile() {
  return (
    <div className="reporter-content">
      <section className="reporter-panel">
        <h3>Profil Saya</h3>
        <p className="reporter-description">
          Informasi akun pelapor.
        </p>
        <div className="reporter-empty">
          <UserRound size={35} />
          <p>Informasi profil akan ditambahkan pada langkah berikutnya.</p>
        </div>
      </section>
    </div>
  );
}

import "./reporter.css";