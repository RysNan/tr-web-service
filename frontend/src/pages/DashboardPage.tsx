import { useEffect, useState } from 'react';
import { useAuth } from '../context/AuthContext';
import api from '../services/api';

interface Stats {
  mahasiswa: number;
  dosen: number;
  mataKuliah: number;
  kelas: number;
}

export default function DashboardPage() {
  const { user, isAdmin } = useAuth();
  const [stats, setStats] = useState<Stats>({ mahasiswa: 0, dosen: 0, mataKuliah: 0, kelas: 0 });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const [mhs, dsn, mk, kls] = await Promise.all([
          api.get('/mahasiswa').catch(() => ({ data: [] })),
          api.get('/dosen').catch(() => ({ data: [] })),
          api.get('/mata-kuliah').catch(() => ({ data: [] })),
          api.get('/kelas').catch(() => ({ data: [] })),
        ]);
        setStats({
          mahasiswa: mhs.data.totalElements ?? (Array.isArray(mhs.data) ? mhs.data.length : (mhs.data.content?.length || 0)),
          dosen: dsn.data.totalElements ?? (Array.isArray(dsn.data) ? dsn.data.length : (dsn.data.content?.length || 0)),
          mataKuliah: mk.data.totalElements ?? (Array.isArray(mk.data) ? mk.data.length : (mk.data.content?.length || 0)),
          kelas: kls.data.totalElements ?? (Array.isArray(kls.data) ? kls.data.length : (kls.data.content?.length || 0)),
        });
      } catch {
        // stats remain 0
      } finally {
        setLoading(false);
      }
    };
    fetchStats();
  }, []);

  return (
    <div>
      <h1 style={{ fontSize: '24px', fontWeight: 800, marginBottom: '8px' }}>
        Selamat Datang, {user?.nama || user?.username}! 👋
      </h1>
      <p className="text-muted mb-3" style={{ fontSize: '14px' }}>
        {isAdmin
          ? 'Anda login sebagai Administrator. Kelola seluruh data akademik di sini.'
          : `Anda login sebagai ${user?.role?.toLowerCase()}. Lihat data akademik Anda.`}
      </p>

      {user?.status === 'PENDING' ? (
        <div style={{ background: 'var(--warning-muted)', border: '1px solid var(--warning)', borderRadius: '8px', padding: '16px', color: 'var(--warning)' }}>
          <h3 style={{ margin: '0 0 8px 0', display: 'flex', alignItems: 'center', gap: '8px' }}>
            <span>⏳</span> Menunggu Persetujuan Admin
          </h3>
          <p style={{ margin: 0, fontSize: '14px', lineHeight: 1.5 }}>
            Akun Anda saat ini sedang dalam status <strong>PENDING</strong>. Anda belum dapat mengakses fitur akademik sampai Administrator menyetujui pendaftaran Anda.
          </p>
        </div>
      ) : loading ? (
        <div className="loading-page">
          <div className="spinner" />
        </div>
      ) : (
        <div className="stats-grid">
          <div className="stat-card">
            <div
              className="stat-card-icon"
              style={{ background: 'var(--accent-muted)', color: 'var(--accent-hover)' }}
            >
              🎓
            </div>
            <div className="stat-card-value">{stats.mahasiswa}</div>
            <div className="stat-card-label">Mahasiswa</div>
          </div>

          <div className="stat-card">
            <div
              className="stat-card-icon"
              style={{ background: 'var(--success-muted)', color: 'var(--success)' }}
            >
              👨‍🏫
            </div>
            <div className="stat-card-value">{stats.dosen}</div>
            <div className="stat-card-label">Dosen</div>
          </div>

          <div className="stat-card">
            <div
              className="stat-card-icon"
              style={{ background: 'var(--info-muted)', color: 'var(--info)' }}
            >
              📚
            </div>
            <div className="stat-card-value">{stats.mataKuliah}</div>
            <div className="stat-card-label">Mata Kuliah</div>
          </div>

          <div className="stat-card">
            <div
              className="stat-card-icon"
              style={{ background: 'var(--warning-muted)', color: 'var(--warning)' }}
            >
              🏫
            </div>
            <div className="stat-card-value">{stats.kelas}</div>
            <div className="stat-card-label">Kelas</div>
          </div>
        </div>
      )}
    </div>
  );
}
