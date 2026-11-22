package it.demo.dto;

import jakarta.validation.constraints.Size;

import java.util.Date;
import java.util.List;

public record ContoCorrenteDTO(
    Integer numeroConto,
    Double saldo,
    Date dataApertura,
    @Size(min = 1, max = 2) List<UtenteDTO> utenti,
    @Size(min = 1) List<MovimentoDTO> movimenti
) {}