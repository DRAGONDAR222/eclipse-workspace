package com.spring.base.entity;

public class StudenteCognomeAnnoDTO {
    private String cognome;
    private int annoNascita;

    public StudenteCognomeAnnoDTO(String cognome, int annoNascita) {
        this.cognome = cognome;
        this.annoNascita = annoNascita;
    }

    public String getCognome() {
        return cognome;
    }

    public int getAnnoNascita() {
        return annoNascita;
    }
}
