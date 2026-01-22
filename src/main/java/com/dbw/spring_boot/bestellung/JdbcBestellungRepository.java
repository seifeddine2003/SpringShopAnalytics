package com.dbw.spring_boot.bestellung;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcBestellungRepository implements BestellungRepository {

    private final JdbcTemplate jdbc;

    public JdbcBestellungRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Bestellung> findAll() {
        return jdbc.query(
                "SELECT * FROM bestellung",
                new BeanPropertyRowMapper<>(Bestellung.class)
        );
    }

    @Override
    public Bestellung findById(Integer id) {
        try {
            return jdbc.queryForObject(
                    "SELECT * FROM bestellung WHERE bestellung_id = ?",
                    new BeanPropertyRowMapper<>(Bestellung.class),
                    id
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Bestellung b) {
        jdbc.update(
                "INSERT INTO bestellung (datum, status, mitarbeiterzuweis, kunde_id) VALUES (?, ?, ?, ?)",
                b.getDatum(),
                b.getStatus(),
                b.getMitarbeiterzuweis(),
                b.getKundeId()
        );
    }
}
