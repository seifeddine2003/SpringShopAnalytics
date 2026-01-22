package com.dbw.spring_boot.Report;

public class MitarbeiterUebersichtResponse {

    private Integer personalNr;
    private Integer anzahlVerwalteterBestellungen;
    private Integer anzahlAngelegterProdukte;

    public MitarbeiterUebersichtResponse() {}

    public Integer getPersonalNr() {
        return personalNr;
    }

    public void setPersonalNr(Integer personalNr) {
        this.personalNr = personalNr;
    }

    public Integer getAnzahlVerwalteterBestellungen() {
        return anzahlVerwalteterBestellungen;
    }

    public void setAnzahlVerwalteterBestellungen(Integer anzahlVerwalteterBestellungen) {
        this.anzahlVerwalteterBestellungen = anzahlVerwalteterBestellungen;
    }

    public Integer getAnzahlAngelegterProdukte() {
        return anzahlAngelegterProdukte;
    }

    public void setAnzahlAngelegterProdukte(Integer anzahlAngelegterProdukte) {
        this.anzahlAngelegterProdukte = anzahlAngelegterProdukte;
    }
}
