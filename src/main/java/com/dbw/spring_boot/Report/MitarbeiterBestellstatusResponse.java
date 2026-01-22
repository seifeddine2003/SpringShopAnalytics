package com.dbw.spring_boot.Report;

public class MitarbeiterBestellstatusResponse {

    private Integer personalNr;
    private String status;
    private Integer anzahlBestellungen;

    public MitarbeiterBestellstatusResponse() {}

    public Integer getPersonalNr() {
        return personalNr;
    }

    public void setPersonalNr(Integer personalNr) {
        this.personalNr = personalNr;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getAnzahlBestellungen() {
        return anzahlBestellungen;
    }

    public void setAnzahlBestellungen(Integer anzahlBestellungen) {
        this.anzahlBestellungen = anzahlBestellungen;
    }
}
