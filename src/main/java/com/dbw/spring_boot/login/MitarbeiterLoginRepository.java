package com.dbw.spring_boot.login;

public interface MitarbeiterLoginRepository {

    MitarbeiterLoginResponse login(Integer personalNr, String passwort);
}
