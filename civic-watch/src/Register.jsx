
import React, { useState } from "react";
import { User, Mail, LockKeyhole } from "lucide-react";
import "./login.css";

export default function Register({ onBack }) {
  const [nama, setNama] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  async function handleSubmit(e) {
    e.preventDefault();

    try {
      const response = await fetch(`${import.meta.env.VITE_API_URL}/auth/register`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({ nama, email, password }),
      });

      const data = await response.json();

      if (!response.ok) {
        throw new Error(data.message || "Pendaftaran gagal.");
      }

      alert("Pendaftaran berhasil! Silakan login.");
      onBack();
    } catch (error) {
      alert(error.message);
    }
  }

  return (
    <div className="login-page">
      <form className="login-card" onSubmit={handleSubmit}>
        <div className="login-logo">!</div>
        <h1>DAFTAR LAPOR!</h1>
        <p>Buat akun sebagai Pelapor</p>

        <label>Nama Lengkap</label>
        <div className="login-input">
          <User size={18} />
          <input
            type="text"
            placeholder="Masukkan nama lengkap"
            value={nama}
            onChange={(e) => setNama(e.target.value)}
            required
          />
        </div>

        <label>Email</label>
        <div className="login-input">
          <Mail size={18} />
          <input
            type="email"
            placeholder="Masukkan email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />
        </div>

        <label>Password</label>
        <div className="login-input">
          <LockKeyhole size={18} />
          <input
            type="password"
            placeholder="Minimal 8 karakter"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            minLength={8}
            required
          />
        </div>

        <button type="submit">Daftar</button>

        <p style={{ marginTop: "18px" }}>
          Sudah punya akun?{" "}
          <span
            onClick={onBack}
            style={{ color: "#e11d48", cursor: "pointer", fontWeight: "600" }}
          >
            Login di sini
          </span>
        </p>
      </form>
    </div>
  );
}
