package com.embg.backend.alergi;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/siswa-alergi")
class SiswaAlergiController {
    private final SiswaAlergiService service;

    SiswaAlergiController(SiswaAlergiService service) {
        this.service = service;
    }

    record TambahRequest(int sekolahId, String namaSiswa, String jenisAlergi) {
    }

    @GetMapping
    List<SiswaAlergi> daftar(@RequestParam("sekolahId") int sekolahId) {
        return service.daftar(sekolahId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void tambah(@RequestBody TambahRequest request) {
        service.tambah(request.sekolahId(), request.namaSiswa(), request.jenisAlergi());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void hapus(@PathVariable("id") int id) {
        service.hapus(id);
    }
}
