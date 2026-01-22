package com.dbw.spring_boot.produkt;

import java.util.List;

public interface ProduktRepository {

    List<Produkt> findAll();

    Produkt findBySku(String sku);

    void save(Produkt produkt);

    void deleteBySku(String sku);

    void updateLagerbestand(String sku, Integer lagerbestand);
}
