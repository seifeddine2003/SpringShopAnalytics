package com.dbw.spring_boot.adresse;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class JdbcAdresseRepository implements AdresseRepository {
    private final JdbcTemplate jdbc;

    public JdbcAdresseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Adresse> findAll() {
        List<Adresse> adressen = jdbc.query(
                "SELECT * FROM adresse",
                new BeanPropertyRowMapper<>(Adresse.class)
        );
        return adressen != null ? adressen : List.of();
    }

    @Override
    public Adresse findById(Integer id) {
        try {
            return jdbc.queryForObject(
                    "SELECT * FROM adresse WHERE adresse_id = ?",
                    new BeanPropertyRowMapper<>(Adresse.class),
                    id
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Adresse a) {
        if (a.getAdresseId() == null) {
            String sql = "INSERT INTO adresse (aktiv, strasse, hausnummer, plz, ort, land) VALUES (?, ?, ?, ?, ?, ?)";
            jdbc.update(sql, a.isAktiv(), a.getStrasse(), a.getHausnummer(),  Integer.parseInt(a.getPlz()), a.getOrt(), a.getLand());
        } else {
            String sql = "UPDATE adresse SET aktiv = ?, strasse = ?, hausnummer = ?, plz = ?, ort = ?, land = ? WHERE adresse_id = ?";
            jdbc.update(sql, a.isAktiv(), a.getStrasse(), a.getHausnummer(),  Integer.parseInt(a.getPlz()), a.getOrt(), a.getLand(), a.getAdresseId());
        }
    }

    @Override
    public void delete(Integer id) {
        jdbc.update("DELETE FROM adresse WHERE adresse_id = ?", id);
    }
}
