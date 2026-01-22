package com.dbw.spring_boot.login;

public class MitarbeiterLoginRequest {

    private Integer personalNr;
    private String passwort;

    public MitarbeiterLoginRequest() {}

    public Integer getPersonalNr() {
        return personalNr;
    }

    public void setPersonalNr(Integer personalNr) {
        this.personalNr = personalNr;
    }

    public String getPasswort() {
        return passwort;
    }

    public void setPasswort(String passwort) {
        this.passwort = passwort;
    }
}
