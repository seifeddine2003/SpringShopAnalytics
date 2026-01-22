package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.Report.MitarbeiterUebersichtRepository;
import com.dbw.spring_boot.Report.MitarbeiterUebersichtResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/report/mitarbeiter")
public class MitarbeiterUebersichtController {

    private final MitarbeiterUebersichtRepository repository;

    public MitarbeiterUebersichtController(MitarbeiterUebersichtRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/uebersicht")
    public List<MitarbeiterUebersichtResponse> getUebersicht() {
        return repository.findAll();
    }
}
