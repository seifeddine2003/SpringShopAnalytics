package com.dbw.spring_boot.adresse;

public class Adresse {
    private Integer adresseId;
    private boolean aktiv;
    private String strasse;
    private String hausnummer;
    private String plz;
    private String ort;
    private String land;

    public Adresse() {}

    public Adresse(Integer adresseId, boolean aktiv, String strasse, String hausnummer, String plz, String ort, String land) {
        this.adresseId = adresseId;
        this.aktiv = aktiv;
        this.strasse = strasse;
        this.hausnummer = hausnummer;
        this.plz = plz;
        this.ort = ort;
        this.land = land;
    }

    public Integer getAdresseId() {
        return adresseId;
    }

    public boolean isAktiv() {
        return aktiv;
    }

    public String getStrasse() {
        return strasse;
    }

    public String getHausnummer() {
        return hausnummer;
    }

    public String getPlz() {
        return plz;
    }

    public String getOrt() {
        return ort;
    }

    public String getLand() {
        return land;
    }

    public void setAdresseId(Integer adresseId) {
        this.adresseId = adresseId;
    }

    public void setAktiv(boolean aktiv) {
        this.aktiv = aktiv;
    }

    public void setStrasse(String strasse) {
        this.strasse = strasse;
    }

    public void setHausnummer(String hausnummer) {
        this.hausnummer = hausnummer;
    }

    public void setPlz(String plz) {
        this.plz = plz;
    }

    public void setOrt(String ort) {
        this.ort = ort;
    }

    public void setLand(String land) {
        this.land = land;
    }
}
