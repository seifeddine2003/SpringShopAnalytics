package com.dbw.spring_boot.Report;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcReportRepository implements ReportRepository {

    private final JdbcTemplate jdbc;

    public JdbcReportRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<KundeSummeAnzahlResponse> findKundeSummeAnzahl() {
        return jdbc.query(
                "select * from v_kunde_summe_anzahl_bestellungen",
                new BeanPropertyRowMapper<>(KundeSummeAnzahlResponse.class)
        );
    }
}
