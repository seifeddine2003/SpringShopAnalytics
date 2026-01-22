package com.dbw.spring_boot.mitarbeiter;

import java.util.List;

public interface MitarbeiterRepository {

    List<Mitarbeiter> findAll();

    Mitarbeiter findById(Integer personalNr);

    void save(Mitarbeiter mitarbeiter);

    void delete(Integer personalNr);

    Mitarbeiter login(Integer personalNr, String passwort);
}
