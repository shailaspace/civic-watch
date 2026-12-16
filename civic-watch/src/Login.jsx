
import React, { useState } from "react";
import { LockKeyhole, Mail, Eye, EyeOff } from "lucide-react";
import "./login.css";

export default function Login({ onLogin, onRegister }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  function handleSubmit(e) {
    e.preventDefault();

    if (!email || !password) {
      alert("Email dan password wajib diisi.");
      return;
    }

    onLogin(email, password);
  }

  return (
    <div className="login-page">
      <form className="login-card" onSubmit={handleSubmit}>
        <div className="login-logo">!</div>
        <h1>LAPOR!</h1>
        <p>Portal Pelaporan Kerusakan Fasilitas Umum</p>

        <label>Email</label>
        <div className="login-input">
          <Mail size={18} />
          <input
            type="email"
            placeholder="Masukkan email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
        </div>

        <label>Password</label>
        <div className="login-input">
          <LockKeyhole size={18} />
          <input
            type={showPassword ? "text" : "password"}
            placeholder="Masukkan password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
          <button
            type="button"
            onClick={() => setShowPassword(!showPassword)}
            className="toggle-password"
          >
            {showPassword ? <EyeOff size={18} /> : <Eye size={18} />}
          </button>
        </div>

        <button type="submit">Masuk</button>

        <p style={{ marginTop: "18px" }}>
          Belum punya akun?{" "}
          <span
            onClick={onRegister}
            style={{
              color: "#e11d48",
              cursor: "pointer",
              fontWeight: "600",
            }}
          >
            Daftar sebagai Pelapor
          </span>
        </p>
      </form>
    </div>
  );
}
