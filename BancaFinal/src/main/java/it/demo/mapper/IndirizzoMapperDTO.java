package it.demo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import it.demo.dto.IndirizzoDTO;
import it.demo.entity.Indirizzo;

@Mapper(componentModel = "spring")
public interface IndirizzoMapperDTO {

    IndirizzoMapperDTO INSTANCE = Mappers.getMapper(IndirizzoMapperDTO.class);

    // Mappa Indirizzo → IndirizzoDTO
    IndirizzoDTO toDTO(Indirizzo indirizzo);

    // Mappa IndirizzoDTO → Indirizzo
    Indirizzo toEntity(IndirizzoDTO indirizzoDTO);
}