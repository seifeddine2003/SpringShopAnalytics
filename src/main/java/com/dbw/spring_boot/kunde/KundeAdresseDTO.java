package com.dbw.spring_boot.kunde;

import com.dbw.spring_boot.adresse.Adresse;

public class KundeAdresseDTO {

    private String typ;
    private Adresse adresse;

    public KundeAdresseDTO() {}

    public KundeAdresseDTO(String typ, Adresse adresse) {
        this.typ = typ;
        this.adresse = adresse;
    }

    public String getTyp() {
        return typ;
    }

    public void setTyp(String typ) {
        this.typ = typ;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }
}
