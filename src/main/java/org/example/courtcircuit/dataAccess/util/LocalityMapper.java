package org.example.courtcircuit.dataAccess.util;

import org.example.courtcircuit.dataAccess.entity.LocalityEntity;
import org.example.courtcircuit.model.Locality;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LocalityMapper {
    LocalityEntity localityModelToLocalityEntity(Locality locality);

    Locality localityEntityToLocalityModel(LocalityEntity localityEntity);
}
