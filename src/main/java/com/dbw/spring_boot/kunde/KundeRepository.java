package com.dbw.spring_boot.kunde;

import java.util.List;

public interface KundeRepository {

    List<Kunde> findAll();

    Kunde findById(Integer id);

    Kunde findByEmail(String email);

    void save(Kunde kunde);

    void update(Kunde kunde);
}
