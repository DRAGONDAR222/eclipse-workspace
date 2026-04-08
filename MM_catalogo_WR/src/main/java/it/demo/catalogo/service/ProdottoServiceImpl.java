package it.demo.catalogo.service;


import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.demo.catalogo.dto.ProdottoDTO;
import it.demo.catalogo.entity.Prodotto;
import it.demo.catalogo.repository.ProdottoRepository;
import it.demo.catalogo.utility.ProdottoUtility;


@Service
@Transactional
public class ProdottoServiceImpl implements ProdottoService{
	

	@Autowired
	private ProdottoRepository daoP;
	
	@Autowired
	private ProdottoUtility utilP;
	

		@Override
		public void registraProdotto(ProdottoDTO dto) {
			Prodotto p  = utilP.daProdottoDTOAProdottoSenzaId(dto);
			daoP.save(p);			
		}

		@Override
		public ProdottoDTO modificaNomeProdotto(int idProdotto,String nome) {
			Prodotto p = daoP.findById(idProdotto).orElseThrow(()-> new NoSuchElementException("il prodotto richiesto non è presente: " + idProdotto));
			p.setNomeProdotto(nome);
			return utilP.daProdottoAProdottoDTO(p);
		}

		@Override
		public ProdottoDTO modificaQuantitaProdotto(int idProdotto, int quantita) {
			
			Prodotto p = daoP.findById(idProdotto).orElseThrow(()-> new NoSuchElementException("il prodotto richiesto non è presente: " + idProdotto));
			p.setQuantità(quantita);
			return utilP.daProdottoAProdottoDTO(p);
		}

		@Override
		public List<ProdottoDTO> leggiProdotti() {
		    return utilP.daListProdottoAListProdottoDTO(daoP.findAll());
		}


		@Override
		public int getVersioneProdotto(int idProdotto) {
			Prodotto p = daoP.findById(idProdotto).orElseThrow(()-> new NoSuchElementException("il prodotto richiesto non è presente: " + idProdotto));
			return p.getVersione();		
		}
}