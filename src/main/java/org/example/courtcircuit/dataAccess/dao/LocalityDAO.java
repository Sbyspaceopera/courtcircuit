package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.dataAccess.repository.LocalityRepository;
import org.example.courtcircuit.dataAccess.util.LocalityMapper;
import org.example.courtcircuit.model.Locality;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LocalityDAO implements LocalityDataAccess {
    private final LocalityRepository localityRepository;
    private final LocalityMapper localityMapper;

    @Autowired
    public LocalityDAO(LocalityRepository localityRepository, LocalityMapper localityMapper) {
        this.localityRepository = localityRepository;
        this.localityMapper = localityMapper;
    }

    @Override
    public List<Locality> getLocalities() {
        return localityRepository.findAllByOrderByZipCodeAscNameAsc()
                .stream()
                .map(localityMapper::localityEntityToLocalityModel)
                .toList();
    }

    @Override
    public Locality findById(Integer id) {
        return localityRepository.findById(id)
                .map(localityMapper::localityEntityToLocalityModel)
                .orElse(null);
    }
}
