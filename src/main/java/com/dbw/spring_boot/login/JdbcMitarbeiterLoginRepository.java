package com.dbw.spring_boot.login;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class JdbcMitarbeiterLoginRepository implements MitarbeiterLoginRepository {

    private final JdbcTemplate jdbc;

    public JdbcMitarbeiterLoginRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public MitarbeiterLoginResponse login(Integer personalNr, String passwort) {
        String sql = """
            SELECT
                personal_nr   AS personalNr,
                NULL          AS passwort,
                email,
                vorname,
                nachname
            FROM mitarbeiter
            WHERE personal_nr = ?
              AND passwort = ?
        """;

        try {
            return jdbc.queryForObject(
                    sql,
                    new BeanPropertyRowMapper<>(MitarbeiterLoginResponse.class),
                    personalNr,
                    passwort
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
