package com.dbw.spring_boot.login;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcKundeLoginRepository implements KundeLoginRepository {

    private final JdbcTemplate jdbc;

    public JdbcKundeLoginRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public KundeLoginResponse login(String email, String passwort) {
        String sql = """
            SELECT
                kunde_id AS kundeId,
                email,
                vorname,
                nachname,
                NULL AS passwort
            FROM kunde
            WHERE email = ?
              AND passwort = ?
        """;

        try {
            KundeLoginResponse response =
                    jdbc.queryForObject(
                            sql,
                            new BeanPropertyRowMapper<>(KundeLoginResponse.class),
                            email,
                            passwort
                    );

            response.setAdressen(List.of());
            return response;

        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}

