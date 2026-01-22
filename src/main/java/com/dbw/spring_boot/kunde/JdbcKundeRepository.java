package com.dbw.spring_boot.kunde;

import com.dbw.spring_boot.adresse.Adresse;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcKundeRepository implements KundeRepository {

    private final JdbcTemplate jdbc;

    public JdbcKundeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Kunde> findAll() {
        List<Kunde> kunden = jdbc.query(
                "SELECT * FROM kunde",
                new BeanPropertyRowMapper<>(Kunde.class)
        );

        for (Kunde k : kunden) {
            k.setAdressen(fetchAdressenForKunde(k.getKundeId()));
        }
        return kunden;
    }

    @Override
    public Kunde findById(Integer id) {
        try {
            Kunde k = jdbc.queryForObject(
                    "SELECT * FROM kunde WHERE kunde_id = ?",
                    new BeanPropertyRowMapper<>(Kunde.class),
                    id
            );
            k.setAdressen(fetchAdressenForKunde(id));
            return k;
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public Kunde findByEmail(String email) {
        try {
            Kunde k = jdbc.queryForObject(
                    "SELECT * FROM kunde WHERE email = ?",
                    new BeanPropertyRowMapper<>(Kunde.class),
                    email
            );
            k.setAdressen(fetchAdressenForKunde(k.getKundeId()));
            return k;
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    private List<KundeAdresseDTO> fetchAdressenForKunde(Integer kundeId) {
        String sql = """
                SELECT kha.typ, a.*
                FROM adresse a
                JOIN kunde_hat_adressen kha ON a.adresse_id = kha.adresse_id
                WHERE kha.kunde_id = ?
                """;

        return jdbc.query(sql, (rs, rowNum) -> {
            Adresse adresse = new Adresse();
            adresse.setAdresseId(rs.getInt("adresse_id"));
            adresse.setStrasse(rs.getString("strasse"));
            adresse.setHausnummer(rs.getString("hausnummer"));
            adresse.setPlz(rs.getString("plz"));
            adresse.setOrt(rs.getString("ort"));
            adresse.setLand(rs.getString("land"));
            adresse.setAktiv(rs.getBoolean("aktiv"));

            return new KundeAdresseDTO(rs.getString("typ"), adresse);
        }, kundeId);
    }

    @Override
    public void save(Kunde k) {
        jdbc.update(
                "INSERT INTO kunde (vorname, nachname, email, passwort) VALUES (?, ?, ?, ?)",
                k.getVorname(), k.getNachname(), k.getEmail(), k.getPasswort()
        );
    }

    @Override
    public void update(Kunde k) {
        jdbc.update(
                "UPDATE kunde SET vorname=?, nachname=?, email=?, passwort=? WHERE kunde_id=?",
                k.getVorname(), k.getNachname(), k.getEmail(), k.getPasswort(), k.getKundeId()
        );
    }
}
