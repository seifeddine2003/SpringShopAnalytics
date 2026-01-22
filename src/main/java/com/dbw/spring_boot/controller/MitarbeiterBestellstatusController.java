package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.Report.MitarbeiterBestellstatusRepository;
import com.dbw.spring_boot.Report.MitarbeiterBestellstatusResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/report/mitarbeiter")
public class MitarbeiterBestellstatusController {

    private final MitarbeiterBestellstatusRepository repository;

    public MitarbeiterBestellstatusController(MitarbeiterBestellstatusRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/bestellstatus-uebersicht")
    public List<MitarbeiterBestellstatusResponse> getBestellstatus() {
        return repository.findAll();
    }
}
