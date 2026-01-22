package com.dbw.spring_boot.controller;

import com.dbw.spring_boot.Report.KundeSummeAnzahlResponse;
import com.dbw.spring_boot.Report.ProduktReportRepository;
import com.dbw.spring_boot.Report.ProduktVerkaufszahlenResponse;
import com.dbw.spring_boot.Report.ReportRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/report")
public class ReportController {

    private final ReportRepository repo;

    public ReportController(ReportRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/kunde/summe-anzahl-bestellungen")
    public List<KundeSummeAnzahlResponse> kundeReport() {
        return repo.findKundeSummeAnzahl();
    }
}
