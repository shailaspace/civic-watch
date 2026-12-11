# ! LAPOR! — Admin Dashboard (React + Vite)

Project ini ditulis ulang sebagai GUI website berdasarkan dokumen **GUI Admin.pdf** (8 halaman).

## Menjalankan di Windows
1. Install Node.js versi LTS.
2. Extract ZIP ini.
3. Buka folder `LAPOR-Admin-React` di Visual Studio Code.
4. Pilih Terminal → New Terminal.
5. Jalankan:
   ```bash
   npm install
   npm run dev
   ```
6. Buka alamat `http://localhost:5173` yang muncul di terminal.

## Build untuk Vercel
```bash
npm run build
```
Framework: Vite · Build command: `npm run build` · Output directory: `dist`.

## Catatan
- Navigasi tujuh menu sidebar dan halaman Detail Laporan menghasilkan delapan tampilan pada PDF.
- Pencarian, pagination, filter prioritas, sorting skor, pemilihan laporan, penilaian, dan perubahan status berjalan di sisi browser.
- Data masih berupa data contoh lokal di React state. Belum ada database, login sungguhan, upload foto, atau backend/API.
- Tampilan mengikuti referensi PDF; perbedaan kecil dapat terjadi karena ukuran layar, font, dan browser.
