package it.demo.catalogo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.demo.catalogo.dto.ProdottoDTO;
import it.demo.catalogo.entity.Prodotto;
import it.demo.catalogo.repository.ProdottoRepository;
import it.demo.catalogo.utility.ProdottoUtility;

@Service
@Transactional
public class CatalogoServiceImpl implements CatalogoService {

    private final ProdottoRepository repository;
    private final ProdottoUtility utility;

    public CatalogoServiceImpl(ProdottoRepository repository, ProdottoUtility utility) {
        this.repository = repository;
        this.utility = utility;
    }

    @Override
    public List<ProdottoDTO> leggiProdotti(int idProdotto) {
        return repository.findById(idProdotto)
                         .map(List::of)
                         .orElse(List.of())
                         .stream()
                         .map(utility::daProdottoAProdottoDTO)
                         .collect(Collectors.toList());
    }


}