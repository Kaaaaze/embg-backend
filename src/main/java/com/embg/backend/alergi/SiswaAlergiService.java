package com.embg.backend.alergi;

import com.embg.backend.sekolah.SekolahService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
class SiswaAlergiService {
    private final SiswaAlergiRepository repository;
    private final SekolahService sekolahService;

    SiswaAlergiService(SiswaAlergiRepository repository, SekolahService sekolahService) {
        this.repository = repository;
        this.sekolahService = sekolahService;
    }

    void tambah(int sekolahId, String nama, String alergi) {
        String namaBersih = wajibValid(nama, "Nama siswa");
        String alergiBersih = wajibValid(alergi, "Jenis alergi");
        pastikanSekolahAda(sekolahId);
        repository.simpan(sekolahId, namaBersih, alergiBersih);
    }

    List<SiswaAlergi> daftar(int sekolahId) {
        pastikanSekolahAda(sekolahId);
        return repository.ambilBySekolah(sekolahId);
    }

    void hapus(int id) {
        if (repository.hapus(id) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Data tidak ditemukan");
        }
    }

    private void pastikanSekolahAda(int sekolahId) {
        if (!sekolahService.sekolahAda(sekolahId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Sekolah tidak ditemukan");
        }
    }

    private String wajibValid(String nilai, String field) {
        if (nilai == null || nilai.isBlank() || nilai.trim().length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    field + " wajib diisi, maksimal 100 karakter");
        }
        return nilai.trim();
    }
}