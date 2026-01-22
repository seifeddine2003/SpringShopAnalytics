package com.dbw.spring_boot.login;

public class KundeLoginRequest {

    private String email;
    private String passwort;

    public KundeLoginRequest() {}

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
}
