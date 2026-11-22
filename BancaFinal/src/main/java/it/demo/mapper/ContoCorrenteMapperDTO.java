package it.demo.mapper;

import org.mapstruct.Mapper;
import it.demo.dto.ContoCorrenteDTO;
import it.demo.entity.ContoCorrente;

@Mapper(componentModel = "spring", uses = {UtenteMapperDTO.class, MovimentoMapperDTO.class})
public interface ContoCorrenteMapperDTO {

    // Mappa ContoCorrente → ContoCorrenteDTO
    ContoCorrenteDTO toDTO(ContoCorrente conto);

    // Mappa ContoCorrenteDTO → ContoCorrente
    ContoCorrente toEntity(ContoCorrenteDTO contoDTO);
}