package com.dbw.spring_boot.bestellung;

import java.time.LocalDateTime;

public class Bestellung {

    private Integer bestellungId;
    private LocalDateTime datum;
    private String status;
    private Integer mitarbeiterzuweis;
    private Integer kundeId;

    public Bestellung() {}

    public Integer getBestellungId() {
        return bestellungId;
    }

    public void setBestellungId(Integer bestellungId) {
        this.bestellungId = bestellungId;
    }

    public LocalDateTime getDatum() {
        return datum;
    }

    public void setDatum(LocalDateTime datum) {
        this.datum = datum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getMitarbeiterzuweis() {
        return mitarbeiterzuweis;
    }

    public void setMitarbeiterzuweis(Integer mitarbeiterzuweis) {
        this.mitarbeiterzuweis = mitarbeiterzuweis;
    }

    public Integer getKundeId() {
        return kundeId;
    }

    public void setKundeId(Integer kundeId) {
        this.kundeId = kundeId;
    }
}
