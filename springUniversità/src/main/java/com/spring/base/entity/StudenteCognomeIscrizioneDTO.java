package com.spring.base.entity;

public class StudenteCognomeIscrizioneDTO {
    private String cognome;
    private int annoIscrizione;

    public StudenteCognomeIscrizioneDTO(String cognome, int annoIscrizione) {
        this.cognome = cognome;
        this.annoIscrizione = annoIscrizione;
    }

    public String getCognome() {
        return cognome;
    }

    public int getAnnoIscrizione() {
        return annoIscrizione;
    }
    
}
