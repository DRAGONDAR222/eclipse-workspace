package it.demo.catalogo.service;

import java.util.List;

import it.demo.catalogo.dto.ProdottoDTO;

public interface ProdottoService {

	public void registraProdotto(ProdottoDTO dto);
	public ProdottoDTO modificaNomeProdotto(int idProdotto,String nome);
	public ProdottoDTO modificaQuantitaProdotto(int idProdotto, int quantita);
	
	public List<ProdottoDTO> leggiProdotti();
	public int getVersioneProdotto(int idProdotto);
}
