package com.dbw.spring_boot.Report;

import java.math.BigDecimal;

public class KundeSummeAnzahlResponse {
    private Integer kundeId;
    private String email;
    private Integer anzahlBestellungen;
    private BigDecimal gesamtsumme;

    public Integer getKundeId() {
        return kundeId;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAnzahlBestellungen() {
        return anzahlBestellungen;
    }

    public BigDecimal getGesamtsumme() {
        return gesamtsumme;
    }

    public void setKundeId(Integer kundeId) {
        this.kundeId = kundeId;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAnzahlBestellungen(Integer anzahlBestellungen) {
        this.anzahlBestellungen = anzahlBestellungen;
    }

    public void setGesamtsumme(BigDecimal gesamtsumme) {
        this.gesamtsumme = gesamtsumme;
    }
}
