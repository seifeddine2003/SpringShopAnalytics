package com.dbw.spring_boot.Report;

import java.util.List;

public interface ReportRepository {
    List<KundeSummeAnzahlResponse> findKundeSummeAnzahl();
}
