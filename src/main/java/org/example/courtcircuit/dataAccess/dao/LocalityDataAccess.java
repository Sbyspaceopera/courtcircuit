package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.model.Locality;

import java.util.List;

public interface LocalityDataAccess {
    List<Locality> getLocalities();

    // Returns null when the locality does not exist
    Locality findById(Integer id);
}
