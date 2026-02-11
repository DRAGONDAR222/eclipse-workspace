package com.spring.base.controller;

import java.util.List;
import java.util.Set;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.base.entity.ProfessoreDTO;
import com.spring.base.service.ProfessoreService;

@RestController
@RequestMapping(path="/professori")
public class ProfessoreController {

    private ProfessoreService service = new ProfessoreService();
    
    @GetMapping(path="/salva", consumes="application/json")
    public boolean salva(@RequestBody ProfessoreDTO professore) {
        return service.registra(professore);
    }
    
    @GetMapping(path="/cerca/{id}", produces="application/json")
    public ProfessoreDTO visualizza(@PathVariable int id) {
        return service.cercaPerId(id);
    }
    
    @GetMapping(path="/cancella/{id}", produces="application/json")
    public ProfessoreDTO cancella(@PathVariable int id) {
        return service.cancellaProfessore(id);
    }
    
    @GetMapping(path="all", produces="application/json")
    public List<ProfessoreDTO> visualizzaProfessori() {
        return service.ritornaProfessori();
    }
    
    @GetMapping(path="modificaMateria/{id}", produces="application/json")
    public ProfessoreDTO modificaMateria(@PathVariable int id, String materia) {
        return service.modificaMateria(materia, id);
    }
    
    @GetMapping(path="conMateria/{materia}", produces="application/json")
    public List<ProfessoreDTO> getProfessoriConMateria(String materia) {
        return service.getProfessoriConMateria(materia);
    }
    
    @GetMapping(path="ordinatiPerCognome", produces="application/json")
    public List<ProfessoreDTO> getProfessoriOrdinatiPerCognome() {
        return service.getProfessoriOrdinatiPerCognome();
    }
    
    @GetMapping(path="materie", produces="application/json")
    public Set<String> getMaterie() {
        return service.getMaterie();
    }
    
}
