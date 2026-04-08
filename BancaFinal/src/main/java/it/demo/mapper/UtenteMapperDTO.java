package it.demo.mapper;

import org.mapstruct.Mapper;

import it.demo.dto.UtenteDTO;
import it.demo.entity.Utente;

@Mapper(componentModel = "spring", uses = {IndirizzoMapperDTO.class})
public interface UtenteMapperDTO {

    // Mappa Utente → UtenteDTO
    UtenteDTO toDTO(Utente utente);

    // Mappa UtenteDTO → Utente
    Utente toEntity(UtenteDTO utenteDTO);
}