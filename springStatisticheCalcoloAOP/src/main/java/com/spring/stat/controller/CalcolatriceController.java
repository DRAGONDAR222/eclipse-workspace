package com.spring.stat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.stat.service.OperazioniService;
import com.spring.stat.service.ReportService;

@RestController
@RequestMapping(path="/calcolatrice")
public class CalcolatriceController {

    @Autowired
    private ReportService reportService;
    @Autowired
    private OperazioniService operazioniService;

    
    @GetMapping("/somma")
    public Double somma(@RequestParam double a, @RequestParam double b) {
       return operazioniService.somma(a, b);
    }

    @GetMapping("/sottrai")
    public Double sottrai(@RequestParam double a, @RequestParam double b) {
        return operazioniService.sottrai(a, b);
    }

    @GetMapping("/moltiplica")
    public Double moltiplica(@RequestParam double a, @RequestParam double b) {
        return operazioniService.moltiplica(a, b);
    }

    @GetMapping("/dividi")
    public Double dividi(@RequestParam double a, @RequestParam double b) {
        return operazioniService.dividi(a, b);
    }
    
    @GetMapping("/occorrenza/{operazione}")
    public Integer getOccorrenza(@PathVariable String operazione) {
    	return reportService.getOccorenza(operazione); 
    }

    @GetMapping("/occorrenze/totale")
    public Integer getTotaleOccorrenze() {
        return reportService.getTutteOccorenze();
    }
}
