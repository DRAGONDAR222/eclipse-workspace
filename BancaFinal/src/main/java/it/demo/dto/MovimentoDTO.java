package it.demo.dto;

import java.util.Date;

import it.demo.entity.tipoMovimento;

public record MovimentoDTO(
    Integer idMovimento,
    tipoMovimento tipo,
    Integer importo,
    Date dataOperazione,
    ContoCorrenteDTO contoCorrente // riferimento solo al DTO
) {}