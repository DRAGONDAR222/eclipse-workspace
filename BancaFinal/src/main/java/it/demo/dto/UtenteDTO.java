package it.demo.dto;

public record UtenteDTO(
    Integer idUtente,
    String nome,
    String cognome,
    String mail,
    Integer telefono,
    IndirizzoDTO indirizzo // riferimento solo ad un altro DTO
) {}