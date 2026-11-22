package it.demo.catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.demo.catalogo.dto.ProdottoDTO;
import it.demo.catalogo.service.ProdottoService;
import it.demo.catalogo.service.ProdottoServiceImpl;

@RestController
@RequestMapping("/catalogo")
public class ProdottoController {

	@Autowired
	private ProdottoService serviceD;
	
	@PatchMapping(path="/nomi/{idProdotto}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProdottoDTO> modificaNomeProdotto(@PathVariable Integer idProdotto,@RequestBody ProdottoDTO dto) {
		return ResponseEntity.ok(serviceD.modificaNomeProdotto(idProdotto, dto.getNomeProdotto()));
	}
	
	//@GetMapping( consumes = MediaType.APPLICATION_JSON_VALUE)
	public void registraProdotto(@RequestBody ProdottoDTO dto) {
		serviceD.registraProdotto(dto);
		//return ResponseEntity.noContent().build();
	}
	
	@PatchMapping(path="/quantita/{idProdotto}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProdottoDTO> modificaQuantitaProdotto(@PathVariable Integer idProdotto,@RequestBody ProdottoDTO dto) {
		return ResponseEntity.ok(serviceD.modificaQuantitaProdotto(idProdotto, dto.getQuantità()));
	}
	
	@GetMapping(path="/{idProdotto}/versione")
	public Integer checkVersioneProdotto(@PathVariable Integer idProdotto) {
//		try {
//			int n = r.nextInt(5000);
//			System.out.println("servizio degrada per >>>>>>>>>>>>>> ["+ Thread.currentThread().getName()+ "]" + n +" secondi");
//			Thread.sleep(n);
//			System.out.println("servizio ripristinato ["+ Thread.currentThread().getName()+ "]");
//		} catch (InterruptedException e) {
//		}
		return serviceD.getVersioneProdotto(idProdotto);
	}
	
	@GetMapping()
	public List<ProdottoDTO> leggiProdotti() {
		return serviceD.leggiProdotti();

	}
}

