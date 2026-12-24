package com.embg.backend.sekolah;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
class SekolahRepository {
    private final JdbcTemplate jdbc;

    SekolahRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    boolean adaSekolah(int id) {
        Integer jumlah = jdbc.queryForObject(
                "SELECT COUNT(*) FROM user WHERE id = ? AND role = 'sekolah'", Integer.class, id);
        return jumlah != null && jumlah > 0;
    }
}