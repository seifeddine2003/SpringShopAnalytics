package com.dbw.spring_boot.bestellung;

import java.util.List;

public interface BestellungRepository {

    List<Bestellung> findAll();

    Bestellung findById(Integer id);

    void save(Bestellung bestellung);
}
