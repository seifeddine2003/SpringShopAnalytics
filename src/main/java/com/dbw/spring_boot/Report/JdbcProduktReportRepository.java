package com.dbw.spring_boot.Report;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcProduktReportRepository implements ProduktReportRepository {

    private final JdbcTemplate jdbc;

    public JdbcProduktReportRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<ProduktVerkaufszahlenResponse> findAll() {
        String sql = """
            select
                sku,
                name,
                gesamtverkauftemenge as "gesamtVerkaufteMenge",
                umsatz,
                anzahlbestellungen as "anzahlBestellungen"
            from v_produkt_verkaufszahlen
            """;

        return jdbc.query(
                sql,
                new BeanPropertyRowMapper<>(ProduktVerkaufszahlenResponse.class)
        );
    }
}
