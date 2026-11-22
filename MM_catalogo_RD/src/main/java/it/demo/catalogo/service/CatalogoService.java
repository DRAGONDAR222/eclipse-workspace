package it.demo.catalogo.service;

import java.util.List;

import it.demo.catalogo.dto.ProdottoDTO;

public interface CatalogoService {

	public List<ProdottoDTO> leggiProdotti(int idProdotto);

}
