package it.demo.mapper;

import org.mapstruct.Mapper;
import it.demo.dto.MovimentoDTO;
import it.demo.entity.Movimento;

@Mapper(componentModel = "spring", uses = {ContoCorrenteMapperDTO.class})
public interface MovimentoMapperDTO {

    // Mappa Movimento → MovimentoDTO
    MovimentoDTO toDTO(Movimento movimento);

    // Mappa MovimentoDTO → Movimento
    Movimento toEntity(MovimentoDTO movimentoDTO);
}