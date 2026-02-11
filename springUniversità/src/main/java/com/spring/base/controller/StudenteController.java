package com.spring.base.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.base.entity.StudenteDTO;
import com.spring.base.entity.StudenteCognomeAnnoDTO;
import com.spring.base.entity.StudenteCognomeIscrizioneDTO;
import com.spring.base.service.StudenteService;

@RestController
@RequestMapping(path="/studenti")
public class StudenteController {

    private StudenteService service = new StudenteService();
    
    @GetMapping(path="/salva", consumes="application/json")
    public boolean salva(@RequestBody StudenteDTO studente) {
        return service.registra(studente);
    }
    
    @GetMapping(path="/cerca/{matricola}", produces="application/json")
    public StudenteDTO visualizza(@PathVariable int matricola) {
        return service.cercaPerMatricola(matricola);
    }
    
    @GetMapping(path="/cancella/{matricola}", produces="application/json")
    public StudenteDTO cancella(@PathVariable int matricola) {
        return service.cancellaStudente(matricola);
    }
    
    @GetMapping(path="all", produces="application/json")
    public List<StudenteDTO> visualizzaStudenti() {
        return service.ritornaStudenti();
    }
    
    @GetMapping(path="modificaIndirizzo/{matricola}", produces="application/json")
    public StudenteDTO modificaIndirizzo(@PathVariable int matricola, String indirizzo) {
        return service.modificaIndirizzo(indirizzo, matricola);
    }
    
    @GetMapping(path="nomiStudenti", produces="application/json")
    public List<String> getNomiStudenti() {
        return service.getNomiStudenti();
    }
    
    @GetMapping(path="studentePiuGiovane", produces="application/json")
    public Optional<StudenteCognomeAnnoDTO> getStudentePiuGiovane() {
        return service.getStudentePiuGiovane();
    }
    
    @GetMapping(path="studentePiuDatato", produces="application/json")
    public Optional<StudenteCognomeIscrizioneDTO> getStudentePiuDatato() {
        return service.getStudentePiuDatato();
    }
    
}
