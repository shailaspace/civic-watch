import React, { useMemo, useState } from "react";
import { createRoot } from "react-dom/client";
import {
  LayoutDashboard, ClipboardList, Gauge, Flag, RefreshCw,
  History, ChartNoAxesColumn, LogOut, Search, ChevronDown,
  ChevronLeft, ChevronRight, ArrowLeft, Eye, X, Check,
  CalendarDays, MapPin, UserRound, AlertCircle, Menu
} from "lucide-react";
import "./style.css";
import ReporterApp from "./reporter/ReporterApp";
import Login from "./Login";

const NAV = [
  ["dashboard", "Dashboard", LayoutDashboard],
  ["reports", "Semua Laporan", ClipboardList],
  ["assessment", "Penilaian Kerusakan", Gauge],
  ["priority", "Prioritas Laporan", Flag],
  ["status", "Ubah Status", RefreshCw],
  ["history", "Riwayat Laporan", History],
  ["statistics", "Statistik", ChartNoAxesColumn],
];

const initialReports = [
  { id:"LPR-0021", title:"Jalan Berlubang", category:"Fasilitas Umum", location:"Jl. Merdeka No. 12", date:"21 Nov 2026", status:"Selesai", score:93, damage:5, impact:5, urgency:4, reporter:"Budi Santoso", phone:"0812-3456-7890", description:"Terdapat lubang besar di badan jalan yang membahayakan pengendara, terutama saat malam hari dan ketika hujan.", note:"Lubang besar membahayakan pengendara. Perlu penanganan segera.", history:[
    {status:"Selesai", date:"24 Nov 2026, 16:05", actor:"Nama Admin", note:"Perbaikan jalan telah selesai dan fasilitas dapat digunakan kembali."},
    {status:"Dalam Pengerjaan", date:"22 Nov 2026, 13:40", actor:"Nama Admin", note:"Laporan telah diverifikasi. Petugas mulai melakukan perbaikan jalan."},
    {status:"Menunggu Verifikasi", date:"21 Nov 2026, 09:12", actor:"Nama Pelapor", note:"Laporan kerusakan berhasil dikirim dan menunggu verifikasi admin."}
  ]},
  { id:"LPR-0022", title:"Plafon Bocor", category:"Bangunan", location:"Jl. Rusak, Bangsal", date:"21 Jan 2026", status:"Diproses", score:80, damage:4, impact:4, urgency:4, reporter:"Siti Aminah", phone:"0813-1111-2222", description:"Plafon mengalami kebocoran ketika hujan turun.", note:"Perlu pemeriksaan bagian atap." , history:[]},
  { id:"LPR-0020", title:"Lampu Jalan Mati", category:"Penerangan", location:"Jl. Sudirman", date:"12 Nov 2026", status:"Menunggu", score:60, damage:3, impact:3, urgency:3, reporter:"Andi", phone:"0812-2222-3333", description:"Lampu penerangan jalan tidak menyala.", note:"", history:[]},
  { id:"LPR-0019", title:"Pipa Air Pecah", category:"Air", location:"Taman Kota", date:"03 Nov 2026", status:"Selesai", score:67, damage:4, impact:3, urgency:3, reporter:"Rina", phone:"0812-3333-4444", description:"Pipa air pecah dan menyebabkan genangan.", note:"Pipa sudah diperbaiki.", history:[]},
  { id:"LPR-0018", title:"Pagar Roboh", category:"Fasilitas Umum", location:"Jl. Melati 5", date:"28 Okt 2026", status:"Diproses", score:87, damage:5, impact:4, urgency:4, reporter:"Doni", phone:"0812-4444-5555", description:"Pagar pembatas roboh dan mengganggu akses.", note:"", history:[]},
  { id:"LPR-0017", title:"Jalan Retak", category:"Fasilitas Umum", location:"Jl. Kenanga", date:"17 Okt 2026", status:"Selesai", score:45, damage:2, impact:2, urgency:3, reporter:"Maya", phone:"0812-5555-6666", description:"Permukaan jalan mengalami retakan.", note:"", history:[]},
  { id:"LPR-0016", title:"Saluran Tersumbat", category:"Fasilitas Umum", location:"Jl. Mawar", date:"09 Okt 2026", status:"Menunggu", score:40, damage:2, impact:2, urgency:2, reporter:"Tono", phone:"0812-6666-7777", description:"Saluran air tersumbat sampah.", note:"", history:[]},
  { id:"LPR-0015", title:"Dinding Retak", category:"Bangunan", location:"Balai Warga", date:"30 Sep 2026", status:"Selesai", score:52, damage:3, impact:2, urgency:3, reporter:"Lina", phone:"0812-7777-8888", description:"Dinding bangunan terlihat retak.", note:"", history:[]},
  { id:"LPR-0014", title:"Rambu Rusak", category:"Fasilitas Umum", location:"Jl. Pahlawan", date:"19 Sep 2026", status:"Diproses", score:55, damage:3, impact:3, urgency:2, reporter:"Fajar", phone:"0812-8888-9999", description:"Rambu lalu lintas rusak.", note:"", history:[]},
  { id:"LPR-0013", title:"Atap Bocor", category:"Bangunan", location:"Gedung Serbaguna", date:"12 Agu 2026", status:"Selesai", score:48, damage:2, impact:2, urgency:3, reporter:"Nia", phone:"0812-9999-0000", description:"Atap gedung mengalami kebocoran.", note:"", history:[]},
  { id:"LPR-0012", title:"Saluran Air Rusak", category:"Air", location:"Taman Selatan", date:"18 Jul 2026", status:"Selesai", score:72, damage:4, impact:3, urgency:4, reporter:"Rudi", phone:"0812-0000-1111", description:"Saluran air mengalami kerusakan.", note:"", history:[]},
  { id:"LPR-0011", title:"Lampu Taman Mati", category:"Penerangan", location:"Taman Utara", date:"04 Jul 2026", status:"Selesai", score:58, damage:3, impact:3, urgency:2, reporter:"Dewi", phone:"0812-1212-1212", description:"Lampu taman tidak berfungsi.", note:"", history:[]}
];

const statusClass = s => s === "Selesai" ? "done" : s === "Diproses" || s === "Dalam Pengerjaan" ? "progress" : "waiting";
const priority = score => score >= 80 ? "Tinggi" : score >= 50 ? "Sedang" : "Rendah";
const dateLabel = "Data hingga 27 Nov 2026";

function AdminApp({ onLogout }) {
  const [page, setPage] = useState("dashboard");
  const [reports, setReports] = useState(initialReports);
  const [selectedId, setSelectedId] = useState("LPR-0021");
  const [search, setSearch] = useState("");
  const [pageNo, setPageNo] = useState(0);
  const [priorityFilter, setPriorityFilter] = useState("Semua Prioritas");
  const [sortOrder, setSortOrder] = useState("Skor Tertinggi");
  const [assessment, setAssessment] = useState({damage:5, impact:5, urgency:4, note:"Lubang besar membahayakan pengendara. Perlu penanganan segera."});
  const [newStatus, setNewStatus] = useState("Diproses");
  const [statusDate, setStatusDate] = useState("27 Nov 2026");
  const [statusNote, setStatusNote] = useState("Laporan telah diverifikasi. Petugas akan memeriksa lampu di lokasi.");
  const [historyId, setHistoryId] = useState("LPR-0021");
  const [mobileNav, setMobileNav] = useState(false);
  const selected = reports.find(r => r.id === selectedId) || reports[0];
  const historyReport = reports.find(r => r.id === historyId) || reports[0];

  const go = (p, id) => {
    if (id) setSelectedId(id);
    setPage(p); setMobileNav(false);
  };
  const updateReport = (id, patch) => setReports(old => old.map(r => r.id === id ? {...r, ...patch} : r));
  const score = Math.round(((Number(assessment.damage)+Number(assessment.impact)+Number(assessment.urgency))/15)*100);
  const filtered = useMemo(() => reports.filter(r => `${r.title} ${r.location} ${r.id} ${r.status}`.toLowerCase().includes(search.toLowerCase())), [reports, search]);
  const priorityRows = useMemo(() => {
    let rows = [...reports];
    if(priorityFilter !== "Semua Prioritas") rows = rows.filter(r => priority(r.score) === priorityFilter);
    rows.sort((a,b) => sortOrder === "Skor Tertinggi" ? b.score-a.score : a.score-b.score);
    return rows;
  }, [reports, priorityFilter, sortOrder]);
  const completed = reports.filter(r=>r.status==="Selesai").length;
  const processing = reports.filter(r=>r.status==="Diproses" || r.status==="Dalam Pengerjaan").length;
  const waiting = reports.filter(r=>r.status==="Menunggu").length;
  const high = reports.filter(r=>priority(r.score)==="Tinggi").length;
  const medium = reports.filter(r=>priority(r.score)==="Sedang").length;
  const low = reports.filter(r=>priority(r.score)==="Rendah").length;

  const saveAssessment = () => {
    updateReport(selected.id, {damage:+assessment.damage, impact:+assessment.impact, urgency:+assessment.urgency, score, note:assessment.note});
    alert("Penilaian berhasil disimpan.");
  };
  const saveStatus = () => {
    const hist = [{status:newStatus==="Diproses"?"Dalam Pengerjaan":newStatus, date:`${statusDate}, 10:00`, actor:"Nama Admin", note:statusNote}, ...selected.history];
    updateReport(selected.id, {status:newStatus, history:hist});
    alert("Status laporan berhasil diperbarui.");
  };

  return <div className="app-shell">
    <button className="mobile-menu" onClick={()=>setMobileNav(!mobileNav)} aria-label="Menu"><Menu size={21}/></button>
    {mobileNav && <div className="scrim" onClick={()=>setMobileNav(false)}/>}
    <aside className={`sidebar ${mobileNav?"open":""}`}>
      <div className="brand"><span className="brand-mark">!</span><span>LAPOR!</span></div>
      <nav>{NAV.map(([id,label,Icon])=><button key={id} className={`nav-link ${page===id || (page==="detail"&&id==="reports")?"active":""}`} onClick={()=>go(id)}><Icon size={17}/><span>{label}</span></button>)}</nav>
      <button className="logout" onClick={onLogout}><LogOut size={17}/> Keluar</button>
    </aside>
    <main className="main">
      <header className="topbar">
        <div className="page-heading">
          <h1>{pageTitle(page)}</h1>
          <p>{pageSubtitle(page)}</p>
        </div>
        <div className="admin-pill"><span className="avatar">N</span><span>Nama Admin</span></div>
      </header>
      {page==="dashboard" && <Dashboard reports={reports} completed={completed} processing={processing} go={go}/>}
      {page==="reports" && <ReportsPage reports={filtered} search={search} setSearch={v=>{setSearch(v);setPageNo(0)}} pageNo={pageNo} setPageNo={setPageNo} go={go}/>}
      {page==="detail" && <DetailPage report={selected} go={go}/>}
      {page==="priority" && <PriorityPage rows={priorityRows} high={high} medium={medium} low={low} filter={priorityFilter} setFilter={setPriorityFilter} sort={sortOrder} setSort={setSortOrder} go={go}/>}
      {page==="history" && <HistoryPage report={historyReport} reports={reports} historyId={historyId} setHistoryId={setHistoryId} go={go}/>}
      {page==="assessment" && <AssessmentPage reports={reports} selected={selected} setSelected={setSelectedId} assessment={assessment} setAssessment={setAssessment} score={score} save={saveAssessment}/>}
      {page==="status" && <StatusPage reports={reports} selected={selected} setSelected={setSelectedId} newStatus={newStatus} setNewStatus={setNewStatus} date={statusDate} setDate={setStatusDate} note={statusNote} setNote={setStatusNote} save={saveStatus}/>}
      {page==="statistics" && <StatisticsPage reports={reports} completed={completed} processing={processing} waiting={waiting}/>}
    </main>
  </div>;
}

function pageTitle(p){return ({dashboard:"Dashboard",reports:"Semua Laporan",detail:"Detail Laporan",assessment:"Penilaian Kerusakan",priority:"Prioritas Laporan",status:"Ubah Status Laporan",history:"Riwayat Laporan",statistics:"Statistik Laporan"})[p]||"Dashboard"}
function pageSubtitle(p){return ({dashboard:"Ringkasan seluruh laporan masuk",reports:"Daftar semua laporan kerusakan yang masuk",detail:"Jalan Berlubang · #LPR-0021",assessment:"Berikan penilaian tingkat kerusakan laporan",priority:"Skor dan kategori prioritas penanganan laporan",status:"Perbarui status penanganan laporan",history:"Lihat riwayat perubahan status laporan",statistics:"Ringkasan statistik dan perkembangan laporan"})[p]||""}
function StatCard({label,value,tone=""}){return <div className="stat-card"><span>{label}</span><strong className={tone}>{value}</strong></div>}
function Status({value}){return <span className={`status ${statusClass(value)}`}>{value}</span>}
function Dashboard({reports,completed,processing,go}){
 const recent=[reports[0],reports[1],reports[2],reports[3]];
 return <><section className="welcome"><div><h2>Halo, [Nama]!</h2><p>Sambutan hangat, [Nama]! Pantau dan kelola laporan kerusakan hari ini.</p></div><button className="button white" onClick={()=>go("reports")}>Lihat Semua Laporan</button></section>
 <div className="stats-grid"><StatCard label="Laporan" value="12" tone="pink"/><StatCard label="Selesai" value="8" tone="green"/><StatCard label="Diproses" value="3" tone="deep"/></div>
 <section className="panel"><h3>Laporan Terbaru</h3><div className="recent-list">{recent.map(r=><button className="recent-row" key={r.id} onClick={()=>go("detail",r.id)}><span className="recent-name"><b>{r.title}</b><small>{r.location}</small></span><span className="recent-date">{r.date}</span><Status value={r.status}/></button>)}</div></section></>;
}
function ReportsPage({reports,search,setSearch,pageNo,setPageNo,go}){
 const pages=Math.max(1,Math.ceil(reports.length/5)), visible=reports.slice(pageNo*5,pageNo*5+5);
 return <><div className="searchbar"><div className="search-input"><Search size={17}/><input value={search} onChange={e=>setSearch(e.target.value)} placeholder="Cari laporan..."/></div><button className="button primary" onClick={()=>setPageNo(0)}>Cari</button></div>
 <section className="panel table-panel"><table><thead><tr><th>Judul</th><th>Alamat</th><th>Tanggal</th><th>Status</th><th>Aksi</th></tr></thead><tbody>{visible.map(r=><tr key={r.id}><td>{r.title}</td><td>{r.location}</td><td>{r.date}</td><td><Status value={r.status}/></td><td><button className="text-action" onClick={()=>go("detail",r.id)}>Lihat</button></td></tr>)}</tbody></table>
 <div className="table-footer"><span>Menampilkan {visible.length} dari {reports.length} laporan</span><div><button className="button light" disabled={pageNo===0} onClick={()=>setPageNo(Math.max(0,pageNo-1))}>Sebelumnya</button><button className="button primary" disabled={pageNo>=pages-1} onClick={()=>setPageNo(Math.min(pages-1,pageNo+1))}>Berikutnya</button></div></div></section></>;
}
function DetailPage({report:r,go}){
 return <div className="detail-grid"><section className="panel detail-main"><div className="photo-placeholder">Foto Kerusakan</div><div className="detail-title"><h2>{r.title}</h2><Status value={r.status}/></div><p className="muted">Kategori: {r.category} <i>·</i> Dikirim: {r.date}</p><p className="muted"><MapPin size={14}/> Lokasi: {r.location}</p><p className="description">{r.description}</p><div className="reporter"><b>Informasi Pelapor</b><p>Nama Pelapor&nbsp; · &nbsp;{r.phone}</p></div><div className="button-row"><button className="button outline" onClick={()=>go("assessment",r.id)}>Lihat Penilaian</button><button className="button outline" onClick={()=>{go("history");}}>Lihat Riwayat</button></div></section>
 <aside className="panel detail-side"><h3>Status Laporan</h3><div className="timeline-mini">{(r.history.length?r.history:[{status:"Menunggu Verifikasi",date:r.date},{status:r.status,date:"27 Nov 2026"}]).map((h,i)=><div className="mini-event" key={i}><span className={`dot ${i===0&&r.status==="Selesai"?"green":""}`}/><div><b>{h.status}</b><small>{h.date}</small></div></div>)}</div><button className="button outline full" onClick={()=>go("reports")}>Kembali ke Daftar</button><h3 className="manage-title">Pengelolaan Laporan</h3><p className="muted">Penilaian dan prioritas telah tersedia untuk laporan ini.</p><button className="button primary full" onClick={()=>go("status",r.id)}>Ubah Status</button><button className="button outline full" onClick={()=>go("priority",r.id)}>Lihat Prioritas</button></aside></div>;
}
function PriorityPage({rows,high,medium,low,filter,setFilter,sort,setSort,go}){
 return <><div className="stats-grid"><StatCard label="Prioritas Tinggi" value={high} tone="pink"/><StatCard label="Prioritas Sedang" value={medium} tone="deep"/><StatCard label="Prioritas Rendah" value={low} tone="green"/></div><div className="filter-row"><select value={filter} onChange={e=>setFilter(e.target.value)}><option>Semua Prioritas</option><option>Tinggi</option><option>Sedang</option><option>Rendah</option></select><select value={sort} onChange={e=>setSort(e.target.value)}><option>Skor Tertinggi</option><option>Skor Terendah</option></select></div><section className="panel table-panel"><table><thead><tr><th>Judul</th><th>Skor</th><th>Prioritas</th><th>Status</th><th>Aksi</th></tr></thead><tbody>{rows.slice(0,8).map(r=><tr key={r.id}><td>{r.title}</td><td><b className="score">{r.score}</b></td><td><span className={`priority ${priority(r.score).toLowerCase()}`}>{priority(r.score)}</span></td><td><Status value={r.status}/></td><td><button className="text-action" onClick={()=>go("detail",r.id)}>Lihat</button></td></tr>)}</tbody></table><p className="legend">Tinggi: 80–100&nbsp; · &nbsp;Sedang: 50–79&nbsp; · &nbsp;Rendah: 0–49</p></section></>;
}
function HistoryPage({report:r,reports,historyId,setHistoryId,go}){
 const history=r.history.length?r.history:[{status:r.status,date:r.date,actor:"Nama Admin",note:"Status laporan diperbarui."}];
 return <><div className="select-wide"><select value={historyId} onChange={e=>setHistoryId(e.target.value)}>{reports.map(x=><option value={x.id} key={x.id}>{x.title} · #{x.id}</option>)}</select></div><div className="history-grid"><section className="panel"><h3>Riwayat Perubahan Status</h3><div className="history-list">{history.map((h,i)=><article className="history-item" key={i}><span className={`dot ${i===0&&h.status==="Selesai"?"green":""}`}/><div><b>{h.status}</b><small>{h.date}</small><small>Oleh: {h.actor}</small><p>{h.note}</p></div></article>)}</div></section><aside className="panel summary-panel"><h3>Ringkasan Laporan</h3><h2>{r.title}</h2><p className="muted">#{r.id}</p><label>Lokasi</label><p>{r.location}</p><label>Status Terakhir</label><p><Status value={r.status}/></p><button className="button outline full" onClick={()=>go("detail",r.id)}>Lihat Detail Laporan</button></aside></div></>;
}
function AssessmentPage({reports,selected:r,setSelected,assessment,setAssessment,score,save}){
 const field=(key,label,options)=> <label className="form-field">{label}<select value={assessment[key]} onChange={e=>setAssessment({...assessment,[key]:+e.target.value})}>{options.map(o=><option value={o[0]} key={o[0]}>{o[1]}</option>)}</select></label>;
 return <div className="form-layout"><section className="panel form-panel"><label className="form-field">Pilih Laporan<select value={r.id} onChange={e=>setSelected(e.target.value)}>{reports.map(x=><option key={x.id} value={x.id}>{x.title} · #{x.id}</option>)}</select><small>Lokasi: {r.location} &nbsp;·&nbsp; Kategori: {r.category}</small></label>{field("damage","Tingkat Kerusakan",[[1,"Sangat ringan · 1 dari 5"],[2,"Ringan · 2 dari 5"],[3,"Sedang · 3 dari 5"],[4,"Berat · 4 dari 5"],[5,"Berat · 5 dari 5"]])}{field("impact","Dampak terhadap Pengguna",[[1,"Sangat rendah · 1 dari 5"],[2,"Rendah · 2 dari 5"],[3,"Sedang · 3 dari 5"],[4,"Tinggi · 4 dari 5"],[5,"Sangat tinggi · 5 dari 5"]])}{field("urgency","Urgensi Penanganan",[[1,"Rendah · 1 dari 5"],[2,"Cukup rendah · 2 dari 5"],[3,"Sedang · 3 dari 5"],[4,"Tinggi · 4 dari 5"],[5,"Sangat tinggi · 5 dari 5"]])}<label className="form-field">Catatan Penilaian<textarea rows="4" value={assessment.note} onChange={e=>setAssessment({...assessment,note:e.target.value})}/></label><div className="form-actions"><button className="button light" onClick={()=>setAssessment({damage:r.damage,impact:r.impact,urgency:r.urgency,note:r.note})}>Batal</button><button className="button primary" onClick={save}>Simpan Penilaian</button></div></section><aside className="panel score-panel"><h3>Ringkasan Penilaian</h3><label>Skor Prioritas</label><div className="big-score">{score}<small>dari 100</small></div><span className={`priority ${priority(score).toLowerCase()}`}>{priority(score)}</span><p>Total nilai: {+assessment.damage + +assessment.impact + +assessment.urgency} dari 15</p><p className="muted">Skor = ({+assessment.damage + +assessment.impact + +assessment.urgency} / 15) × 100, dibulatkan menjadi {score}.</p><small>Skala penilaian 1–5.</small></aside></div>;
}
function StatusPage({reports,selected:r,setSelected,newStatus,setNewStatus,date,setDate,note,setNote,save}){
 return <div className="form-layout"><section className="panel form-panel"><label className="form-field">Pilih Laporan<select value={r.id} onChange={e=>setSelected(e.target.value)}>{reports.map(x=><option key={x.id} value={x.id}>{x.title} · #{x.id}</option>)}</select><small>Lokasi: {r.location} &nbsp;·&nbsp; Dikirim: {r.date}</small></label><div className="form-field">Status Saat Ini<p><Status value={r.status}/></p></div><label className="form-field">Status Baru<select value={newStatus} onChange={e=>setNewStatus(e.target.value)}><option>Menunggu</option><option>Diproses</option><option>Selesai</option></select></label><label className="form-field">Tanggal Pembaruan<input value={date} onChange={e=>setDate(e.target.value)}/></label><label className="form-field">Catatan Penanganan<textarea rows="4" value={note} onChange={e=>setNote(e.target.value)}/></label><div className="form-actions"><button className="button light" onClick={()=>{setNewStatus(r.status);setNote(r.note)}}>Batal</button><button className="button primary" onClick={save}>Simpan Status</button></div></section><aside className="panel status-info"><h3>Informasi Status</h3><div><b>Menunggu</b><p>Laporan menunggu verifikasi admin.</p></div><div><b>Diproses</b><p>Laporan telah diverifikasi dan sedang ditangani.</p></div><div><b>Selesai</b><p>Penanganan kerusakan telah selesai.</p></div></aside></div>;
}
function StatisticsPage({reports,completed,processing,waiting}){
 const months=["Jan","Feb","Mar","Apr","Mei","Jun","Jul","Agu","Sep","Okt","Nov"], counts=[1,0,0,0,0,0,1,1,2,3,4];
 const cats=[["Fasilitas Umum",6],["Bangunan",3],["Penerangan",2],["Air",1]];
 return <><div className="year-row"><select><option>Tahun 2026</option></select><span>{dateLabel}</span></div><div className="stats-grid"><StatCard label="Laporan" value="12" tone="pink"/><StatCard label="Selesai" value="8" tone="green"/><StatCard label="Diproses" value="3" tone="deep"/></div><div className="chart-grid"><section className="panel chart-panel"><h3>Laporan per Bulan</h3><p className="muted">Jumlah laporan masuk · Januari–November 2026</p><div className="bar-chart">{months.map((m,i)=><div className="bar-col" key={m}><b>{counts[i]||""}</b><div className="bar-track"><span style={{height:`${counts[i]*25}%`}}/></div><small>{m}</small></div>)}</div></section><section className="panel status-chart"><h3>Status Laporan</h3>{[["Selesai",8,"green"],["Diproses",3,"pink"],["Menunggu",1,"gray"]].map(([n,v,c])=><div className="progress-item" key={n}><div><span>{n}</span><b>{v}</b></div><div className="progress-track"><span className={c} style={{width:`${v/12*100}%`}}/></div></div>)}</section></div><section className="panel category-panel"><h3>Laporan per Kategori</h3><div className="category-grid">{cats.map(([n,v])=><div key={n}><span>{n}</span><b>{v}</b><div className="progress-track"><span className="pink" style={{width:`${v/6*100}%`}}/></div></div>)}</div></section></>;
}


function App() {
  const [role, setRole] = useState(null);

  function handleLogin(email, password) {
    if (email === "admin@lapor.com") {
      setRole("admin");
    } else if (email === "pelapor@lapor.com") {
      setRole("reporter");
    } else {
      alert("Akun tidak ditemukan.");
    }
  }

  if (role === "admin") {
    return <AdminApp onLogout={() => setRole(null)} />;
  }

  if (role === "reporter") {
    return <ReporterApp onLogout={() => setRole(null)} />;
  }

  return <Login onLogin={handleLogin} />;
}


createRoot(document.getElementById("root")).render(<App/>);
