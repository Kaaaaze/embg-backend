package com.embg.backend.alergi;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
class SiswaAlergiRepository {
    private final JdbcTemplate jdbc;

    SiswaAlergiRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    void simpan(int sekolahId, String nama, String alergi) {
        jdbc.update("INSERT INTO siswa_alergi (sekolah_id, nama_siswa, jenis_alergi) VALUES (?, ?, ?)",
                sekolahId, nama, alergi);
    }

    List<SiswaAlergi> ambilBySekolah(int sekolahId) {
        return jdbc.query(
                "SELECT id, sekolah_id, nama_siswa, jenis_alergi FROM siswa_alergi WHERE sekolah_id = ? ORDER BY id",
                (rs, baris) -> new SiswaAlergi(
                        rs.getInt("id"),
                        rs.getInt("sekolah_id"),
                        rs.getString("nama_siswa"),
                        rs.getString("jenis_alergi")),
                sekolahId);
    }

    int hapus(int id) {
        return jdbc.update("DELETE FROM siswa_alergi WHERE id = ?", id);
    }
}