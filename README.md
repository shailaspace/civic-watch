# CivicWatch

CivicWatch adalah aplikasi pelaporan dan pemantauan kerusakan fasilitas umum. Aplikasi ini membantu masyarakat melaporkan kerusakan dan membantu admin mengelola laporan.

## Fitur Utama

1. Registrasi dan login pengguna.
2. Pengiriman laporan kerusakan fasilitas umum.
3. Melihat daftar dan detail laporan.
4. Penilaian tingkat kerusakan.
5. Penentuan prioritas laporan.
6. Pembaruan status laporan.
7. Riwayat perubahan status.
8. Dashboard dan statistik laporan.

## Teknologi yang Digunakan

- Java Spring Boot
- React
- Vite
- PostgreSQL
- Neon Database
- Railway
- Vercel

## Hak Akses Pengguna

**Reporter**
- Membuat laporan kerusakan.
- Melihat laporan yang dikirim.

**Admin**
- Melihat seluruh laporan.
- Memberikan penilaian kerusakan.
- Menentukan prioritas laporan.
- Memperbarui status laporan.
- Melihat riwayat dan statistik laporan.

## Menjalankan Aplikasi

Frontend:

1. Masuk ke folder frontend.
2. Jalankan `npm install`.
3. Jalankan `npm run dev`.
4. Buka alamat lokal yang ditampilkan Vite.

Backend:

1. Masuk ke folder `backend-java`.
2. Atur konfigurasi database melalui environment variables.
3. Jalankan aplikasi Spring Boot.

## Konfigurasi Database

Backend membutuhkan environment variables berikut:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Untuk membuat akun admin, gunakan:

- `ADMIN_NAME`
- `ADMIN_EMAIL`
- `ADMIN_PASSWORD`

Jangan membagikan informasi database atau password ke publik.

## Deployment

- Frontend menggunakan Vercel.
- Backend menggunakan Railway.
- Database menggunakan Neon PostgreSQL.

## Tujuan Proyek

Proyek ini dibuat sebagai implementasi pembelajaran Pemrograman Berorientasi Objek (PBO) menggunakan Java.
