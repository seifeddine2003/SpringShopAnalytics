package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.Bestellposition.Bestellposition;
import com.dbw.spring_boot.Bestellposition.BestellpositionRepository;
import com.dbw.spring_boot.Bestellposition.BestellpositionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bestellpositionen")
public class BestellpositionController {

    private final BestellpositionRepository repository;

    public BestellpositionController(BestellpositionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> getAllOrById(@RequestParam(required = false) Integer id) {
        if (id != null) {
            BestellpositionResponse b = repository.findByIdWithGesamtpreis(id);
            return b != null ? ResponseEntity.ok(b) : ResponseEntity.notFound().build();
        }

        List<BestellpositionResponse> list = repository.findAllWithGesamtpreis();
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Bestellposition position) {
        repository.save(position);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam Integer id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
