package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.bestellung.Bestellung;
import com.dbw.spring_boot.bestellung.BestellungRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bestellungen")
public class BestellungController {

    private final BestellungRepository repository;

    public BestellungController(BestellungRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> getAllOrById(@RequestParam(required = false) Integer id) {

        if (id != null) {
            Bestellung b = repository.findById(id);
            return b == null
                    ? ResponseEntity.notFound().build()
                    : ResponseEntity.ok(b);
        }

        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Bestellung bestellung) {
        repository.save(bestellung);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
