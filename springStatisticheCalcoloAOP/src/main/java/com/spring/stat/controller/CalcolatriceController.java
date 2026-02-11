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
    public void somma(@RequestParam double a, @RequestParam double b) {
        operazioniService.somma(a, b);
    }

    @GetMapping("/sottrai")
    public void sottrai(@RequestParam double a, @RequestParam double b) {
        operazioniService.sottrai(a, b);
    }

    @GetMapping("/moltiplica")
    public void moltiplica(@RequestParam double a, @RequestParam double b) {
        operazioniService.moltiplica(a, b);
    }

    @GetMapping("/dividi")
    public void dividi(@RequestParam double a, @RequestParam double b) {
        operazioniService.dividi(a, b);
    }

    
    @GetMapping("/occorrenza/{operazione}")
    public void getOccorrenza(@PathVariable String operazione) {
        reportService.getOccorenza(operazione); 
    }

    @GetMapping("/occorrenze/totale")
    public void getTotaleOccorrenze() {
        reportService.getTutteOccorenze(); 
    }
}
