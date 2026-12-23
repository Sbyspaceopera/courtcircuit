package org.example.courtcircuit.dataAccess.repository;

import org.example.courtcircuit.dataAccess.entity.LocalityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocalityRepository extends JpaRepository<LocalityEntity, Integer> {
    // Used by the drop-down of localities
    List<LocalityEntity> findAllByOrderByZipCodeAscNameAsc();
}
