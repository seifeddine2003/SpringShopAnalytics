package com.dbw.spring_boot.controller;
import com.dbw.spring_boot.mitarbeiter.Mitarbeiter;
import com.dbw.spring_boot.mitarbeiter.MitarbeiterRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mitarbeiter")
public class MitarbeiterController {

    private final MitarbeiterRepository repository;

    public MitarbeiterController(MitarbeiterRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> getMitarbeiter(@RequestParam(required = false) Integer id) {
        if (id != null) {
            Mitarbeiter m = repository.findById(id);
            return m == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(m);
        }
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Mitarbeiter m) {
        repository.save(m);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam Integer id) {
        if (repository.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        repository.delete(id);
        return ResponseEntity.noContent().build();
    }

}