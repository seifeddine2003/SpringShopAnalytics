package com.dbw.spring_boot.Report;

import java.util.List;

public interface MitarbeiterBestellstatusRepository {

    List<MitarbeiterBestellstatusResponse> findAll();
}
