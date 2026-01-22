package com.dbw.spring_boot.mitarbeiter;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcMitarbeiterRepository implements MitarbeiterRepository {

    private final JdbcTemplate jdbc;

    public JdbcMitarbeiterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Mitarbeiter> findAll() {
        return jdbc.query(
                "SELECT * FROM mitarbeiter",
                new BeanPropertyRowMapper<>(Mitarbeiter.class)
        );
    }

    @Override
    public Mitarbeiter findById(Integer personalNr) {
        try {
            return jdbc.queryForObject(
                    "SELECT * FROM mitarbeiter WHERE personal_nr = ?",
                    new BeanPropertyRowMapper<>(Mitarbeiter.class),
                    personalNr
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Mitarbeiter m) {
        String sql = "INSERT INTO mitarbeiter (vorname, nachname, email, passwort) VALUES (?, ?, ?, ?)";
        jdbc.update(sql,
                    m.getVorname(),
                    m.getNachname(),
                    m.getEmail(),
                    m.getPasswort()
        );
    }

    @Override
    public void delete(Integer personalNr) {
        jdbc.update(
                "DELETE FROM mitarbeiter WHERE personal_nr = ?",
                personalNr
        );
    }

    @Override
    public Mitarbeiter login(Integer personalNr, String passwort) {
        try {
            return jdbc.queryForObject(
                    "SELECT * FROM mitarbeiter WHERE personal_nr = ? AND passwort = ?",
                    new BeanPropertyRowMapper<>(Mitarbeiter.class),
                    personalNr, passwort
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
