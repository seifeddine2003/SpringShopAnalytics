package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.kunde.Kunde;
import com.dbw.spring_boot.kunde.KundeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kunden")
public class KundeController {

    private final KundeRepository repository;
    public KundeController(KundeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> getKunde(
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) String email
    ) {

        if (id != null) {
            Kunde k = repository.findById(id);
            return k == null
                    ? ResponseEntity.notFound().build()
                    : ResponseEntity.ok(k);
        }

        if (email != null) {
            Kunde k = repository.findByEmail(email);
            return k == null
                    ? ResponseEntity.notFound().build()
                    : ResponseEntity.ok(k);
        }

        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Kunde k) {
        repository.save(k);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestParam Integer id,
                                       @RequestBody Kunde k) {

        if (repository.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        k.setKundeId(id);
        repository.update(k);
        return ResponseEntity.ok().build();
    }

}
