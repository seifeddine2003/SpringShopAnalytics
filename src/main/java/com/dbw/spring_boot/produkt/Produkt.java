package com.dbw.spring_boot.produkt;

import java.math.BigDecimal;

public class Produkt {

    private String sku;
    private String name;
    private BigDecimal preis;
    private Integer lagerbestand;
    private Integer angelegtVon;

    public Produkt() {}

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPreis() {
        return preis;
    }

    public void setPreis(BigDecimal preis) {
        this.preis = preis;
    }

    public Integer getLagerbestand() {
        return lagerbestand;
    }

    public void setLagerbestand(Integer lagerbestand) {
        this.lagerbestand = lagerbestand;
    }

    public Integer getAngelegtVon() {
        return angelegtVon;
    }

    public void setAngelegtVon(Integer angelegtVon) {
        this.angelegtVon = angelegtVon;
    }
}
