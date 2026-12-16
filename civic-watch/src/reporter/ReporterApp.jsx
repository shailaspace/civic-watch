
import React, { useState, useEffect } from "react";
import {
  LayoutDashboard,
  FilePlus2,
  ClipboardList,
  UserRound,
  LogOut,
  Clock,
  CheckCircle2,
  Menu,
  X
} from "lucide-react";

import "./reporter.css";

const API_URL = import.meta.env.VITE_API_URL;

export default function ReporterApp({ onLogout, user }) {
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
            <div className="reporter-avatar">
              {user?.nama?.charAt(0).toUpperCase() || "P"}
            </div>
            <span>{user?.nama || "Nama Pelapor"}</span>
          </div>
        </header>

        {page === "dashboard" && <ReporterDashboard user={user} />}
        {page === "create" && <CreateReport user={user} />}
        {page === "reports" && <MyReports user={user} />}
        {page === "profile" && <ReporterProfile user={user} />}
      </main>
    </div>
  );
}


// DASHBOARD PELAPOR
function ReporterDashboard({ user }) {
  const [reports, setReports] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (!user?.email) {
      setLoading(false);
      return;
    }

    fetch(`${API_URL}/reports?email=${encodeURIComponent(user.email)}`)
      .then((response) => {
        if (!response.ok) {
          throw new Error("Gagal mengambil data laporan.");
        }
        return response.json();
      })
      .then((data) => setReports(data))
      .catch((error) => console.error(error))
      .finally(() => setLoading(false));
  }, [user?.email]);

  const completed = reports.filter(
    (r) => r.status === "Selesai"
  ).length;

  const processing = reports.filter(
    (r) =>
      r.status === "Diproses" ||
      r.status === "Dalam Pengerjaan"
  ).length;

  return (
    <div className="reporter-content">
      <section className="reporter-welcome">
        <div>
          <h2>Halo, {user?.nama || "Pelapor"}! 👋</h2>
          <p>
            Terima kasih telah berpartisipasi menjaga fasilitas umum.
            Mari bersama menciptakan lingkungan yang lebih baik.
          </p>
        </div>

        <div className="reporter-welcome-icon">!</div>
      </section>

      {loading ? (
        <p>Memuat data laporan...</p>
      ) : (
        <>
          <section className="reporter-stats">
            <div className="reporter-stat-card">
              <div className="reporter-stat-icon pink-bg">
                <ClipboardList />
              </div>
              <div>
                <p>Total Laporan</p>
                <h2>{reports.length}</h2>
              </div>
            </div>

            <div className="reporter-stat-card">
              <div className="reporter-stat-icon green-bg">
                <CheckCircle2 />
              </div>
              <div>
                <p>Laporan Selesai</p>
                <h2>{completed}</h2>
              </div>
            </div>

            <div className="reporter-stat-card">
              <div className="reporter-stat-icon orange-bg">
                <Clock />
              </div>
              <div>
                <p>Dalam Proses</p>
                <h2>{processing}</h2>
              </div>
            </div>
          </section>

          <section className="reporter-panel">
            <div className="reporter-panel-heading">
              <div>
                <h3>Laporan Terbaru</h3>
                <p>Daftar laporan yang telah dikirim.</p>
              </div>
            </div>

            {reports.length === 0 ? (
              <div className="reporter-empty">
                <ClipboardList size={35} />
                <p>Belum ada laporan.</p>
              </div>
            ) : (
              reports.slice(0, 3).map((report) => (
                <div className="reporter-stat-card" key={report.id}>
                  <div>
                    <h3>{report.namaFasilitas}</h3>
                    <p>{report.lokasi}</p>
                    <p>Status: {report.status}</p>
                  </div>
                </div>
              ))
            )}
          </section>
        </>
      )}
    </div>
  );
}


// FORM BUAT LAPORAN
function CreateReport({ user }) {
  const [formData, setFormData] = useState({
    namaPelapor: user?.nama || "",
    namaFasilitas: "",
    lokasi: "",
    jenisFasilitas: "",
    deskripsi: "",
    tingkatKerusakan: ""
  });

  function handleChange(e) {
    const { name, value } = e.target;

    setFormData({
      ...formData,
      [name]: value
    });
  }

  async function handleSubmit(e) {
    e.preventDefault();

    try {
      const response = await fetch(`${API_URL}/reports`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          ...formData,
          emailPelapor: user?.email,
          tingkatKerusakan: Number(formData.tingkatKerusakan)
        })
      });

      if (!response.ok) {
        throw new Error("Gagal mengirim laporan.");
      }

      alert("Laporan berhasil dikirim!");

      setFormData({
        namaPelapor: user?.nama || "",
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
          <input
            name="namaPelapor"
            value={formData.namaPelapor}
            readOnly
          />

          <label>Nama Fasilitas</label>
          <input
            name="namaFasilitas"
            value={formData.namaFasilitas}
            onChange={handleChange}
            placeholder="Contoh: Lampu Jalan"
            required
          />

          <label>Lokasi</label>
          <input
            name="lokasi"
            value={formData.lokasi}
            onChange={handleChange}
            placeholder="Masukkan lokasi"
            required
          />

          <label>Jenis Fasilitas</label>
          <input
            name="jenisFasilitas"
            value={formData.jenisFasilitas}
            onChange={handleChange}
            placeholder="Contoh: Penerangan Jalan"
            required
          />

          <label>Deskripsi Kerusakan</label>
          <textarea
            name="deskripsi"
            value={formData.deskripsi}
            onChange={handleChange}
            placeholder="Jelaskan kerusakan..."
            required
          />

          <label>Tingkat Kerusakan</label>
          <select
            name="tingkatKerusakan"
            value={formData.tingkatKerusakan}
            onChange={handleChange}
            required
          >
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


// LAPORAN SAYA
function MyReports({ user }) {
  const [reports, setReports] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (!user?.email) {
      setLoading(false);
      return;
    }

    fetch(`${API_URL}/reports?email=${encodeURIComponent(user.email)}`)
      .then((response) => {
        if (!response.ok) {
          throw new Error("Gagal mengambil data laporan.");
        }
        return response.json();
      })
      .then((data) => setReports(data))
      .catch((error) => console.error(error))
      .finally(() => setLoading(false));
  }, [user?.email]);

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
                <h3>{report.namaFasilitas}</h3>
                <p>{report.lokasi}</p>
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


// PROFIL PELAPOR
function ReporterProfile({ user }) {
  return (
    <div className="reporter-content">
      <section className="reporter-panel">
        <h3>Profil Saya</h3>

        <p className="reporter-description">
          Informasi akun pelapor.
        </p>

        <div className="reporter-stat-card">
          <div>
            <p>Nama</p>
            <h3>{user?.nama || "-"}</h3>

            <p>Email</p>
            <h3>{user?.email || "-"}</h3>

            <p>Role</p>
            <h3>{user?.role || "REPORTER"}</h3>
          </div>
        </div>
      </section>
    </div>
  );
}
