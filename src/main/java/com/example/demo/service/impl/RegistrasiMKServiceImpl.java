package com.example.demo.service.impl;

import com.example.demo.dto.IpkResponse;
import com.example.demo.dto.RegistrasiMKDTO;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.*;
import com.example.demo.repository.KelasRepository;
import com.example.demo.repository.MahasiswaRepository;
import com.example.demo.repository.RegistrasiMKRepository;
import com.example.demo.service.RegistrasiMKService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistrasiMKServiceImpl implements RegistrasiMKService {

    private final RegistrasiMKRepository registrasiMKRepository;
    private final MahasiswaRepository mahasiswaRepository;
    private final KelasRepository kelasRepository;

    @Override
    @Transactional
    public RegistrasiMK registerMataKuliah(RegistrasiMKDTO registrasiMKDTO) {
        Mahasiswa mahasiswa = mahasiswaRepository.findById(registrasiMKDTO.getMahasiswaId())
                .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa not found with id: " + registrasiMKDTO.getMahasiswaId()));

        Kelas kelas = kelasRepository.findById(registrasiMKDTO.getKelasId())
                .orElseThrow(() -> new ResourceNotFoundException("Class not found with id: " + registrasiMKDTO.getKelasId()));

        if (registrasiMKRepository.existsByMahasiswaIdAndKelasId(registrasiMKDTO.getMahasiswaId(), registrasiMKDTO.getKelasId())) {
            throw new BadRequestException("Mahasiswa is already registered in this class");
        }

        // FITUR 2: Validasi Kuota Kelas
        long jumlahTerdaftar = registrasiMKRepository.countByKelasId(kelas.getId());
        if (jumlahTerdaftar >= kelas.getKapasitas()) {
            throw new BadRequestException("Class is full. Capacity: " + kelas.getKapasitas() + ", Enrolled: " + jumlahTerdaftar);
        }

        // FITUR 3: Validasi Prasyarat Mata Kuliah
        List<MataKuliah> prasyaratList = kelas.getMataKuliah().getPrasyarat();
        if (prasyaratList != null && !prasyaratList.isEmpty()) {
            List<RegistrasiMK> riwayatLulus = registrasiMKRepository.findByMahasiswaIdAndNilaiIsNotNull(mahasiswa.getId())
                    .stream()
                    .filter(r -> r.getNilai() != null && r.getNilai().isLulus() && r.getStatus() == StatusPendaftaran.APPROVED)
                    .collect(Collectors.toList());

            Set<Long> mataKuliahLulus = riwayatLulus.stream()
                    .map(r -> r.getKelas().getMataKuliah().getId())
                    .collect(Collectors.toSet());

            List<String> prasyaratBelumLulus = prasyaratList.stream()
                    .filter(mk -> !mataKuliahLulus.contains(mk.getId()))
                    .map(mk -> mk.getKodeMk() + " - " + mk.getNamaMk())
                    .collect(Collectors.toList());

            if (!prasyaratBelumLulus.isEmpty()) {
                throw new BadRequestException("Prerequisite course(s) not yet passed: " + String.join(", ", prasyaratBelumLulus));
            }
        }

        // FITUR 4: Deteksi Bentrok Jadwal
        if (kelas.getHari() != null && kelas.getJamMulai() != null && kelas.getJamSelesai() != null) {
            List<RegistrasiMK> kelasHariIni = registrasiMKRepository.findByMahasiswaIdAndKelasHari(
                    mahasiswa.getId(), kelas.getHari());

            for (RegistrasiMK reg : kelasHariIni) {
                Kelas kelasTerdaftar = reg.getKelas();
                if (kelasTerdaftar.getJamMulai() != null && kelasTerdaftar.getJamSelesai() != null) {
                    boolean bentrok = kelas.getJamMulai().isBefore(kelasTerdaftar.getJamSelesai())
                            && kelas.getJamSelesai().isAfter(kelasTerdaftar.getJamMulai());
                    if (bentrok) {
                        throw new BadRequestException(
                            "Schedule conflict detected with class: " + kelasTerdaftar.getNamaKelas()
                            + " (" + kelasTerdaftar.getJamMulai() + " - " + kelasTerdaftar.getJamSelesai() + ")"
                        );
                    }
                }
            }

            // Cek bentrok jadwal dosen
            List<Kelas> kelasDosen = kelasRepository.findByDosenIdAndHari(kelas.getDosen().getId(), kelas.getHari());
            for (Kelas kelasDosenItem : kelasDosen) {
                if (kelasDosenItem.getId().equals(kelas.getId())) continue;
                if (kelasDosenItem.getJamMulai() != null && kelasDosenItem.getJamSelesai() != null) {
                    boolean bentrok = kelas.getJamMulai().isBefore(kelasDosenItem.getJamSelesai())
                            && kelas.getJamSelesai().isAfter(kelasDosenItem.getJamMulai());
                    if (bentrok) {
                        throw new BadRequestException(
                            "Lecturer schedule conflict: Dosen " + kelas.getDosen().getNama()
                            + " already has class: " + kelasDosenItem.getNamaKelas()
                            + " (" + kelasDosenItem.getJamMulai() + " - " + kelasDosenItem.getJamSelesai() + ")"
                        );
                    }
                }
            }
        }

        StatusPendaftaran status = registrasiMKDTO.getStatus() != null ? registrasiMKDTO.getStatus() : StatusPendaftaran.PENDING;

        RegistrasiMK registration = RegistrasiMK.builder()
                .mahasiswa(mahasiswa)
                .kelas(kelas)
                .tanggalRegistrasi(LocalDate.now())
                .status(status)
                .nilai(registrasiMKDTO.getNilai())
                .build();

        return registrasiMKRepository.save(registration);
    }

    @Override
    public RegistrasiMK getRegistrationById(Long id) {
        return registrasiMKRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id: " + id));
    }

    @Override
    public Page<RegistrasiMK> getAllRegistrations(Pageable pageable) {
        return registrasiMKRepository.findAll(pageable);
    }

    @Override
    public List<RegistrasiMK> getRegistrationsByMahasiswa(Long mahasiswaId) {
        if (!mahasiswaRepository.existsById(mahasiswaId)) {
            throw new ResourceNotFoundException("Mahasiswa not found with id: " + mahasiswaId);
        }
        return registrasiMKRepository.findByMahasiswaId(mahasiswaId);
    }

    @Override
    public List<RegistrasiMK> getRegistrationsByKelas(Long kelasId) {
        if (!kelasRepository.existsById(kelasId)) {
            throw new ResourceNotFoundException("Class not found with id: " + kelasId);
        }
        return registrasiMKRepository.findByKelasId(kelasId);
    }

    @Override
    public List<RegistrasiMK> getRegistrationsByDosen(Long dosenId) {
        return registrasiMKRepository.findByKelasDosenId(dosenId);
    }

    @Override
    public RegistrasiMK updateStatus(Long id, String status) {
        RegistrasiMK registration = getRegistrationById(id);
        registration.setStatus(StatusPendaftaran.valueOf(status.toUpperCase()));
        return registrasiMKRepository.save(registration);
    }

    @Override
    public RegistrasiMK updateNilai(Long id, String nilai) {
        RegistrasiMK registration = getRegistrationById(id);
        registration.setNilai(Grade.valueOf(nilai.toUpperCase()));
        return registrasiMKRepository.save(registration);
    }

    @Override
    public void cancelRegistration(Long id) {
        RegistrasiMK registration = getRegistrationById(id);
        registrasiMKRepository.delete(registration);
    }

    // FITUR 1: Perhitungan IPK / IPS

    @Override
    public IpkResponse calculateIpk(Long mahasiswaId) {
        Mahasiswa mahasiswa = mahasiswaRepository.findById(mahasiswaId)
                .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa not found with id: " + mahasiswaId));

        List<RegistrasiMK> registrasi = registrasiMKRepository.findByMahasiswaIdAndNilaiIsNotNull(mahasiswaId)
                .stream()
                .filter(r -> r.getStatus() == StatusPendaftaran.APPROVED)
                .collect(Collectors.toList());

        Map<Integer, List<RegistrasiMK>> perSemester = registrasi.stream()
                .collect(Collectors.groupingBy(r -> r.getKelas().getSemester()));

        List<IpkResponse.SemesterDetail> rincian = new ArrayList<>();
        double totalBobot = 0;
        int totalSksAmbil = 0;
        int totalSksLulus = 0;

        for (Map.Entry<Integer, List<RegistrasiMK>> entry : new TreeMap<>(perSemester).entrySet()) {
            int semester = entry.getKey();
            List<RegistrasiMK> regSemester = entry.getValue();

            double bobotSemester = 0;
            int sksAmbilSemester = 0;
            int sksLulusSemester = 0;
            List<IpkResponse.MataKuliahNilai> mkNilai = new ArrayList<>();

            for (RegistrasiMK reg : regSemester) {
                MataKuliah mk = reg.getKelas().getMataKuliah();
                int sks = mk.getSks();
                double bobot = reg.getNilai().getBobot();
                boolean lulus = reg.getNilai().isLulus();

                bobotSemester += bobot * sks;
                sksAmbilSemester += sks;
                if (lulus) sksLulusSemester += sks;

                mkNilai.add(IpkResponse.MataKuliahNilai.builder()
                        .kodeMk(mk.getKodeMk())
                        .namaMk(mk.getNamaMk())
                        .sks(sks)
                        .nilai(reg.getNilai().name())
                        .bobotNilai(bobot)
                        .build());
            }

            double ips = sksAmbilSemester > 0 ? Math.round((bobotSemester / sksAmbilSemester) * 100.0) / 100.0 : 0.0;

            rincian.add(IpkResponse.SemesterDetail.builder()
                    .semester(semester)
                    .ips(ips)
                    .sksAmbil(sksAmbilSemester)
                    .sksLulus(sksLulusSemester)
                    .mataKuliah(mkNilai)
                    .build());

            totalBobot += bobotSemester;
            totalSksAmbil += sksAmbilSemester;
            totalSksLulus += sksLulusSemester;
        }

        double ipk = totalSksAmbil > 0 ? Math.round((totalBobot / totalSksAmbil) * 100.0) / 100.0 : 0.0;

        return IpkResponse.builder()
                .mahasiswaId(mahasiswaId)
                .nama(mahasiswa.getNama())
                .nim(mahasiswa.getNim())
                .ipk(ipk)
                .totalSksLulus(totalSksLulus)
                .rincianPerSemester(rincian)
                .build();
    }

    @Override
    public IpkResponse calculateIps(Long mahasiswaId, Integer semester) {
        Mahasiswa mahasiswa = mahasiswaRepository.findById(mahasiswaId)
                .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa not found with id: " + mahasiswaId));

        List<RegistrasiMK> registrasi = registrasiMKRepository
                .findByMahasiswaIdAndNilaiIsNotNullAndKelasSemester(mahasiswaId, semester)
                .stream()
                .filter(r -> r.getStatus() == StatusPendaftaran.APPROVED)
                .collect(Collectors.toList());

        double bobotTotal = 0;
        int sksAmbil = 0;
        int sksLulus = 0;
        List<IpkResponse.MataKuliahNilai> mkNilai = new ArrayList<>();

        for (RegistrasiMK reg : registrasi) {
            MataKuliah mk = reg.getKelas().getMataKuliah();
            int sks = mk.getSks();
            double bobot = reg.getNilai().getBobot();

            bobotTotal += bobot * sks;
            sksAmbil += sks;
            if (reg.getNilai().isLulus()) sksLulus += sks;

            mkNilai.add(IpkResponse.MataKuliahNilai.builder()
                    .kodeMk(mk.getKodeMk())
                    .namaMk(mk.getNamaMk())
                    .sks(sks)
                    .nilai(reg.getNilai().name())
                    .bobotNilai(bobot)
                    .build());
        }

        double ips = sksAmbil > 0 ? Math.round((bobotTotal / sksAmbil) * 100.0) / 100.0 : 0.0;

        IpkResponse.SemesterDetail detail = IpkResponse.SemesterDetail.builder()
                .semester(semester)
                .ips(ips)
                .sksAmbil(sksAmbil)
                .sksLulus(sksLulus)
                .mataKuliah(mkNilai)
                .build();

        return IpkResponse.builder()
                .mahasiswaId(mahasiswaId)
                .nama(mahasiswa.getNama())
                .nim(mahasiswa.getNim())
                .ipk(ips)
                .totalSksLulus(sksLulus)
                .rincianPerSemester(List.of(detail))
                .build();
    }
}
