package com.dbw.spring_boot.login;

public interface KundeLoginRepository {

    KundeLoginResponse login(String email, String passwort);
}
