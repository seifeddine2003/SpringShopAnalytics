package com.dbw.spring_boot.login;

import java.util.List;

public class KundeLoginResponse {

    private Integer kundeId;
    private String email;
    private String vorname;
    private String nachname;
    private String passwort;
    private List<Object> adressen;

    public KundeLoginResponse() {
        this.adressen = List.of();
    }

    public Integer getKundeId() {
        return kundeId;
    }

    public void setKundeId(Integer kundeId) {
        this.kundeId = kundeId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getPasswort() {
        return passwort;
    }

    public void setPasswort(String passwort) {
        this.passwort = passwort;
    }

    public List<Object> getAdressen() {
        return adressen;
    }

    public void setAdressen(List<Object> adressen) {
        this.adressen = adressen;
    }
}
