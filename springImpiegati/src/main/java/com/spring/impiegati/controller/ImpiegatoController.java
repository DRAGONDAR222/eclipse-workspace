package com.spring.impiegati.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.spring.impiegati.dto.ImpiegatoDTO;
import com.spring.impiegati.dto.NomeCognomeDTO;
import com.spring.impiegati.mapper.ImpiegatoService;

@RestController
@RequestMapping("/impiegati")
public class ImpiegatoController {

    @Autowired
    private ImpiegatoService service;

    @PostMapping(consumes = "application/json")
    public void assumi(@RequestBody ImpiegatoDTO dto) {
        service.assumi(dto);
    }

    @GetMapping(path="/{id}", produces = "application/json")
    public ImpiegatoDTO cercaPerMatricola(@PathVariable int id) {
        return service.cercaPerMatricola(id);
    }

    @GetMapping(path="/tutti", produces = "application/json")
    public List<ImpiegatoDTO> visualizzaTutti() {
        return service.visualizzaTutti();
    }

    @DeleteMapping(path="/{id}", produces = "application/json")
    public ImpiegatoDTO cancella(@PathVariable int id) {
        return service.cancella(id);
    }

    @PatchMapping(path="/modificaSalario/{id}/{salario}", produces = "application/json")
    public ImpiegatoDTO modificaSalario(@PathVariable int id, @PathVariable Double salario) {
        return service.modificaSalario(id, salario);
    }

    @DeleteMapping(path="/cancellaNomeCognome/{id}", produces = "application/json")
    public NomeCognomeDTO cancellaRitornaNomeCognome(@PathVariable int id) {
        return service.cancellaRitornaNomeCognome(id);
    }

    @GetMapping(path="/nominativi", produces = "application/json")
    public List<NomeCognomeDTO> visualizzaNominativi() {
        return service.visualizzaNominativi();
    }

    @GetMapping(path="/totaleSalari", produces = "application/json")
    public Double totaleSalari() {
        return service.totaleSalari();
    }

    @GetMapping(path="/ordinatiCognome", produces = "application/json")
    public List<ImpiegatoDTO> visualizzaOrdinatiPerCognome() {
        return service.visualizzaOrdinatiPerCognome();
    }

    @GetMapping(path="/piuDatato", produces = "application/json")
    public ImpiegatoDTO cercaPiuDatato() {
        return service.cercaPiuDatato();
    }

    @GetMapping(path="/riccoPostData/{timestamp}", produces = "application/json")
    public ImpiegatoDTO cercaConMaggioreSalarioPostData(@PathVariable long timestamp) {
        Date date = new Date(timestamp);
        return service.cercaConMaggioreSalarioPostData(date);
    }
}
