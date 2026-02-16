package com.spring.rubrica.entities;

public class RubricaNomeNumeroContattiDTO {
    private String nomeProprietario;
    private int numeroContatti;

    public RubricaNomeNumeroContattiDTO(String nomeProprietario, int numeroContatti) {
        this.nomeProprietario = nomeProprietario;
        this.numeroContatti = numeroContatti;
    }

    public String getNomeProprietario() {
        return nomeProprietario;
    }

    public int getNumeroContatti() {
        return numeroContatti;
    }
}
