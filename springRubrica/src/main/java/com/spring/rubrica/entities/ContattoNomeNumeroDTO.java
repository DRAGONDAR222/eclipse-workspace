package com.spring.rubrica.entities;

public class ContattoNomeNumeroDTO {
    private String nome;
    private int numero;

    public ContattoNomeNumeroDTO(String nome, int numero) {
        this.nome = nome;
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }
}
