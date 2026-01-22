package com.dbw.spring_boot.adresse;
import java.util.List;

public interface AdresseRepository {
    List<Adresse> findAll();
    Adresse findById(Integer id);
    void save(Adresse adresse);
    void delete(Integer id);
}
