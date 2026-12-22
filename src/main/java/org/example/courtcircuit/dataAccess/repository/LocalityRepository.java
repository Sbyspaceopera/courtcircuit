package org.example.courtcircuit.dataAccess.repository;

import org.example.courtcircuit.dataAccess.entity.LocalityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocalityRepository extends JpaRepository<LocalityEntity, Integer> {
    // Will be used for the future drop-down of locality
    List<LocalityEntity> findAllByOrderByZipCodeAscNameAsc();
}
