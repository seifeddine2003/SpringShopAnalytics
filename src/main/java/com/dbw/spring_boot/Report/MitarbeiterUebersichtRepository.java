package com.dbw.spring_boot.Report;

import java.util.List;

public interface MitarbeiterUebersichtRepository {

    List<MitarbeiterUebersichtResponse> findAll();
}
