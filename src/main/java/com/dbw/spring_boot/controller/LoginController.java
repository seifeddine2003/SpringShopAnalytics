package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.login.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {

    private final MitarbeiterLoginRepository mitarbeiterRepo;
    private final KundeLoginRepository kundeRepo;

    public LoginController(MitarbeiterLoginRepository mitarbeiterRepo,
                           KundeLoginRepository kundeRepo) {
        this.mitarbeiterRepo = mitarbeiterRepo;
        this.kundeRepo = kundeRepo;
    }

    @PostMapping("/mitarbeiter")
    public ResponseEntity<MitarbeiterLoginResponse> loginMitarbeiter(
            @RequestBody MitarbeiterLoginRequest request) {

        MitarbeiterLoginResponse response =
                mitarbeiterRepo.login(request.getPersonalNr(), request.getPasswort());

        if (response == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new MitarbeiterLoginResponse());
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/kunde")
    public ResponseEntity<KundeLoginResponse> loginKunde(
            @RequestBody KundeLoginRequest request) {

        KundeLoginResponse response =
                kundeRepo.login(request.getEmail(), request.getPasswort());

        if (response == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new KundeLoginResponse());
        }

        return ResponseEntity.ok(response);
    }
}
