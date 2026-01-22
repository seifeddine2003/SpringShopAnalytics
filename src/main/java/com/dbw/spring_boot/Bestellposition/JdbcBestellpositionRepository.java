package com.dbw.spring_boot.Bestellposition;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcBestellpositionRepository implements BestellpositionRepository {

    private final JdbcTemplate jdbc;

    public JdbcBestellpositionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<BestellpositionResponse> findAllWithGesamtpreis() {
        String sql = """
            SELECT
                bp.position_id AS "positionsId",
                bp.bestellung_id AS "bestellungId",
                bp.sku AS "produktSku",
                bp.menge,
                (bp.menge::numeric * COALESCE(p.preis, 0)) AS "gesamtpreis"
            FROM bestellposition bp
            LEFT JOIN produkt p ON bp.sku = p.sku
        """;

        return jdbc.query(sql,
                          new BeanPropertyRowMapper<>(BestellpositionResponse.class));
    }

    @Override
    public BestellpositionResponse findByIdWithGesamtpreis(Integer id) {
        String sql = """
            SELECT
                bp.position_id AS "positionsId",
                bp.bestellung_id AS "bestellungId",
                bp.sku AS "produktSku",
                bp.menge,
                (bp.menge::numeric * COALESCE(p.preis, 0)) AS "gesamtpreis"
            FROM bestellposition bp
            LEFT JOIN produkt p ON bp.sku = p.sku
            WHERE bp.position_id = ?
        """;

        try {
            return jdbc.queryForObject(
                    sql,
                    new BeanPropertyRowMapper<>(BestellpositionResponse.class),
                    id
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Bestellposition position) {
        Integer count = jdbc.queryForObject(
                "SELECT COUNT(*) FROM produkt WHERE sku = ?",
                Integer.class,
                position.getSku()
        );

        if (count == null || count == 0) {
            throw new IllegalArgumentException("SKU does not exist");
        }

        jdbc.update(
                "INSERT INTO bestellposition (bestellung_id, sku, menge) VALUES (?, ?, ?)",
                position.getBestellungId(),
                position.getSku(),
                position.getMenge()
        );
    }

    @Override
    public void deleteById(Integer id) {
        jdbc.update(
                "DELETE FROM bestellposition WHERE position_id = ?",
                id
        );
    }
}
