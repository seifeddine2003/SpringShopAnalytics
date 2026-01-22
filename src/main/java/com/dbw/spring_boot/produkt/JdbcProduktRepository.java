package com.dbw.spring_boot.produkt;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcProduktRepository implements ProduktRepository {

    private final JdbcTemplate jdbc;

    public JdbcProduktRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Produkt> findAll() {
        return jdbc.query(
                "SELECT * FROM produkt",
                new BeanPropertyRowMapper<>(Produkt.class)
        );
    }

    @Override
    public Produkt findBySku(String sku) {
        try {
            return jdbc.queryForObject(
                    "SELECT * FROM produkt WHERE sku = ?",
                    new BeanPropertyRowMapper<>(Produkt.class),
                    sku
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Produkt p) {
        jdbc.update(
                "INSERT INTO produkt (sku, name, preis, lagerbestand, angelegt_von) VALUES (?, ?, ?, ?, ?)",
                p.getSku(), p.getName(), p.getPreis(), p.getLagerbestand(), p.getAngelegtVon()
        );
    }

    @Override
    public void deleteBySku(String sku) {
        jdbc.update(
                "DELETE FROM produkt WHERE sku = ?",
                sku
        );
    }

    @Override
    public void updateLagerbestand(String sku, Integer lagerbestand) {
        jdbc.update(
                "UPDATE produkt SET lagerbestand = ? WHERE sku = ?",
                lagerbestand, sku
        );
    }
}
