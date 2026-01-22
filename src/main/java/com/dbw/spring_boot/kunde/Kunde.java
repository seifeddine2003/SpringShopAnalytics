package com.dbw.spring_boot.kunde;

import java.util.List;

public class Kunde {

    private Integer kundeId;
    private String vorname;
    private String nachname;
    private String email;
    private String passwort;
    private List<KundeAdresseDTO> adressen;

    public Kunde() {}

    public Integer getKundeId() {
        return kundeId;
    }

    public void setKundeId(Integer kundeId) {
        this.kundeId = kundeId;
    }

    public String getVorname() {
        return vorname;
    }

    public void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public void setNachname(String nachname) {
        this.nachname = nachname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswort() {
        return passwort;
    }

    public void setPasswort(String passwort) {
        this.passwort = passwort;
    }

    public List<KundeAdresseDTO> getAdressen() {
        return adressen;
    }

    public void setAdressen(List<KundeAdresseDTO> adressen) {
        this.adressen = adressen;
    }
}
