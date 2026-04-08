package it.demo.dto;

public record IndirizzoDTO(
    Integer indirizzo,
    String via,
    Integer cap,
    String citta,
    String provincia
) {}