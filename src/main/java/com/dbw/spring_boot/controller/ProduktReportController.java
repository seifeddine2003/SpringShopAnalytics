package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.Report.ProduktReportRepository;
import com.dbw.spring_boot.Report.ProduktVerkaufszahlenResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/report/produkt")
public class ProduktReportController {

    private final ProduktReportRepository repository;

    public ProduktReportController(ProduktReportRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/verkaufszahlen")
    public List<ProduktVerkaufszahlenResponse> getVerkaufszahlen() {
        return repository.findAll();
    }
}
