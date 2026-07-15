import React from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import ProtectedRoute from './components/ProtectedRoute';
import Layout from './components/Layout';
import Login from './pages/Login';
import SemesterManagement from './pages/admin/SemesterManagement';

import MataKuliahManagement from './pages/admin/MataKuliahManagement';
import MahasiswaManagement from './pages/admin/MahasiswaManagement';
import DosenManagement from './pages/admin/DosenManagement';
import KelasManagement from './pages/admin/KelasManagement';

// Placeholder for Dashboards
const AdminDashboard = () => <div style={{padding:'2rem'}}><h2>Admin Dashboard</h2><p>Coming soon...</p></div>;
const MahasiswaDashboard = () => <div style={{padding:'2rem'}}><h2>Mahasiswa Dashboard</h2><p>Coming soon...</p></div>;
const DosenDashboard = () => <div style={{padding:'2rem'}}><h2>Dosen Dashboard</h2><p>Coming soon...</p></div>;
const Placeholder = ({title}: {title:string}) => <div style={{padding:'2rem'}}><h2>{title}</h2><p>Segera hadir! Sedang dalam tahap pengembangan.</p></div>;
const Unauthorized = () => <div style={{padding:'2rem'}}><h2>Unauthorized</h2><p>You don't have access to this page.</p></div>;

function App() {
  return (
    <AuthProvider>
      <div className="app-container">
        <BrowserRouter>
          <Routes>
            <Route path="/login" element={<Login />} />
            
            <Route element={<Layout />}>
              <Route element={<ProtectedRoute allowedRoles={['ADMIN']} />}>
                <Route path="/admin" element={<AdminDashboard />} />
                <Route path="/admin/semester" element={<SemesterManagement />} />
                <Route path="/admin/mata-kuliah" element={<MataKuliahManagement />} />
                <Route path="/admin/kelas" element={<KelasManagement />} />
                <Route path="/admin/mahasiswa" element={<MahasiswaManagement />} />
                <Route path="/admin/dosen" element={<DosenManagement />} />
                <Route path="/admin/persetujuan" element={<Placeholder title="Persetujuan KRS" />} />
              </Route>
              
              <Route element={<ProtectedRoute allowedRoles={['MAHASISWA']} />}>
                <Route path="/mahasiswa" element={<MahasiswaDashboard />} />
                <Route path="/mahasiswa/krs" element={<Placeholder title="Isi KRS" />} />
                <Route path="/mahasiswa/transkrip" element={<Placeholder title="Transkrip & KHS" />} />
              </Route>

              <Route element={<ProtectedRoute allowedRoles={['DOSEN']} />}>
                <Route path="/dosen" element={<DosenDashboard />} />
                <Route path="/dosen/jadwal" element={<Placeholder title="Jadwal Mengajar" />} />
                <Route path="/dosen/input-nilai" element={<Placeholder title="Input Nilai" />} />
              </Route>
            </Route>

            <Route path="/unauthorized" element={<Unauthorized />} />
            <Route path="*" element={<Navigate to="/login" replace />} />
          </Routes>
        </BrowserRouter>
      </div>
    </AuthProvider>
  );
}

export default App;
