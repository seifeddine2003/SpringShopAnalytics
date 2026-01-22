package com.dbw.spring_boot.Report;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcMitarbeiterBestellstatusRepository implements MitarbeiterBestellstatusRepository {

    private final JdbcTemplate jdbc;

    public JdbcMitarbeiterBestellstatusRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<MitarbeiterBestellstatusResponse> findAll() {
        String sql = """
            SELECT 
                personalnr AS "personalNr",
                status,
                anzahlbestellungen AS "anzahlBestellungen"
            FROM v_mitarbeiter_bestellstatus_uebersicht
            """;

        return jdbc.query(sql, new BeanPropertyRowMapper<>(MitarbeiterBestellstatusResponse.class));
    }
}
