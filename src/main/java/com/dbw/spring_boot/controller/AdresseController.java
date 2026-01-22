package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.adresse.Adresse;
import com.dbw.spring_boot.adresse.AdresseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/adressen")
public class AdresseController {

    private final AdresseRepository repository;

    public AdresseController(AdresseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> getAdressen(@RequestParam(required = false) Integer id) {
        if (id != null) {
            Adresse a = repository.findById(id);
            return a != null ? ResponseEntity.ok(a) : ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<Adresse> createAdresse(@RequestBody Adresse a) {
        repository.save(a);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @PutMapping
    public ResponseEntity<Void> updateAdresse(@RequestParam Integer id, @RequestBody Adresse a) {
        Adresse existing = repository.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        a.setAdresseId(id);
        repository.save(a);
        return ResponseEntity.ok().build();
    }


    @DeleteMapping
    public void deleteAdresse(@RequestParam Integer id) {
        repository.delete(id);
    }
}