package com.dbw.spring_boot.Report;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcMitarbeiterUebersichtRepository implements MitarbeiterUebersichtRepository {

    private final JdbcTemplate jdbc;

    public JdbcMitarbeiterUebersichtRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<MitarbeiterUebersichtResponse> findAll() {
        String sql = """
            SELECT
                personalnr AS "personalNr",
                anzahlverwalteterbestellungen AS "anzahlVerwalteterBestellungen",
                anzahlangelegterprodukte AS "anzahlAngelegterProdukte"
            FROM v_mitarbeiter_uebersicht
            """;

        return jdbc.query(sql, new BeanPropertyRowMapper<>(MitarbeiterUebersichtResponse.class));
    }
}
