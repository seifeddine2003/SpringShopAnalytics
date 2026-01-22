package com.dbw.spring_boot.Bestellposition;

import java.util.List;

public interface BestellpositionRepository {

    List<BestellpositionResponse> findAllWithGesamtpreis();

    BestellpositionResponse findByIdWithGesamtpreis(Integer id);

    void save(Bestellposition position);

    void deleteById(Integer id);
}
