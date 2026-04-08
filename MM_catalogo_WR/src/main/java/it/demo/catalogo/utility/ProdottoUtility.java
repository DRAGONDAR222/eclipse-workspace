package it.demo.catalogo.utility;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import it.demo.catalogo.dto.ProdottoDTO;
import it.demo.catalogo.entity.Prodotto;


@Component
public class ProdottoUtility {
	
	public Prodotto daProdottoDTOAProdotto(ProdottoDTO dto) {
		Prodotto p = new Prodotto();
		p.setIdProdotto(dto.getIdProdotto());
		p.setNomeProdotto(dto.getNomeProdotto());
		p.setPrezzo(dto.getPrezzo());
		p.setQuantità(dto.getQuantità());
		
		return p;
	}
	
	public Prodotto daProdottoDTOAProdottoSenzaId(ProdottoDTO dto) {
		Prodotto p = new Prodotto();
		p.setNomeProdotto(dto.getNomeProdotto());
		p.setPrezzo(dto.getPrezzo());
		p.setQuantità(dto.getQuantità());
		
		return p;
	}
	
	public ProdottoDTO daProdottoAProdottoDTO(Prodotto p) {
		ProdottoDTO dto = new ProdottoDTO();
		dto.setIdProdotto(p.getIdProdotto());
		dto.setNomeProdotto(p.getNomeProdotto());
		dto.setPrezzo(p.getPrezzo());
		dto.setQuantità(p.getQuantità());
		
		return dto;
	}
	
	public List<ProdottoDTO> daListProdottoAListProdottoDTO(List<Prodotto> lista){
		List<ProdottoDTO> l = new ArrayList<>();
		for (Prodotto prodotto : lista) 
			l.add(daProdottoAProdottoDTO(prodotto));
		return l;
	}
	
	public List<Prodotto> daListProdottoDTOAListProdotto(List<ProdottoDTO> lista){
		List<Prodotto> l = new ArrayList<>();
		for (ProdottoDTO prodotto : lista) 
			l.add(daProdottoDTOAProdotto(prodotto));
		return l;
	}
}
