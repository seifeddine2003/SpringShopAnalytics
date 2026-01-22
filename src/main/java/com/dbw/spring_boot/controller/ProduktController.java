package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.produkt.Produkt;
import com.dbw.spring_boot.produkt.ProduktRepository;
import com.dbw.spring_boot.produkt.StockUpdateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produkte")
public class ProduktController {

    private final ProduktRepository repository;

    public ProduktController(ProduktRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> getProdukte(@RequestParam(required = false) String sku) {
        if (sku != null) {
            Produkt p = repository.findBySku(sku);
            return p != null ? ResponseEntity.ok(p) : ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Produkt p) {
        repository.save(p);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam String sku) {
        if (repository.findBySku(sku) == null) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteBySku(sku);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping
    public ResponseEntity<Void> updateStock(@RequestParam String sku,
                                            @RequestBody StockUpdateRequest req) {
        if (repository.findBySku(sku) == null) {
            return ResponseEntity.notFound().build();
        }
        repository.updateLagerbestand(sku, req.lagerbestand());
        return ResponseEntity.ok().build();
    }

}
