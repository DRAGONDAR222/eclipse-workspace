package com.spring.rubrica.service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.rubrica.dao.RubricaDAO;
import com.spring.rubrica.entities.Contatto;
import com.spring.rubrica.entities.ContattoDTO;
import com.spring.rubrica.entities.ContattoNomeNumeroDTO;
import com.spring.rubrica.entities.NomiENumeroProprietariRubricheDTO;
import com.spring.rubrica.entities.Rubrica;
import com.spring.rubrica.entities.RubricaDTO;
import com.spring.rubrica.entities.RubricaNomeAnnoDTO;
import com.spring.rubrica.entities.RubricaNomeNumeroContattiDTO;

@Service
public class RubricaService {

	@Autowired
	private RubricaDAO dao = new RubricaDAO();
	
	public void registra(RubricaDTO rubrica) {
		dao.insert(DTOConverter.daDtoAdEntity(rubrica));
	}
	public RubricaDTO cercaPerId(int id) {
		return DTOConverter.daEntityADto(dao.selectById(id));
	}
	public RubricaDTO cancellaRubrica(int rubrica) {
		return DTOConverter.daEntityADto(dao.delete(rubrica));
	}
	
	public List<RubricaDTO> ritornaRubriche() {
	    return dao.selectAll()
	              .stream()
	              .map(DTOConverter::daEntityADto)
	              .toList();
	}
	public Optional<RubricaNomeAnnoDTO> ritornaProprietarioEAnno(int id) {
		return ritornaRubriche()
	            .stream()
	            .filter(r -> r.getId() == id)
	            .findFirst()
	            .map(r -> new RubricaNomeAnnoDTO(
	                    r.getNome(),
	                    r.getAnno()
	            ));
	}
	public RubricaDTO modificaNomeProprietario(RubricaDTO rubrica, String nome){
		Rubrica r = DTOConverter.daDtoAdEntity(rubrica);
		r.setNome(nome);
		return DTOConverter.daEntityADto(r);
	}
	
	public RubricaDTO modificaAnno(RubricaDTO rubrica, int anno){
		Rubrica r = DTOConverter.daDtoAdEntity(rubrica);
		r.setAnno(anno);
		return DTOConverter.daEntityADto(r);
	}
	
	public NomiENumeroProprietariRubricheDTO ritornaNomiENumero() {
		HashSet<String> nomi =	ritornaRubriche()
					.stream()
					.map(n -> n.getNome())
					.collect(Collectors.toCollection(HashSet::new));
		return new NomiENumeroProprietariRubricheDTO(nomi,nomi.size());
	}
	
	public Optional<RubricaNomeAnnoDTO> ritornaProprietarioEAnnoRubricaPiuVecchia() {
	    return ritornaRubriche()
	            .stream()
	            .min(Comparator.comparingInt(RubricaDTO::getAnno))
	            .map(r -> new RubricaNomeAnnoDTO(r.getNome(), r.getAnno()));
	}

	public List<Integer> ritornaAnniCreazione(){
		return ritornaRubriche()
				.stream()
				.map(n -> n.getAnno())
				.sorted()
				.toList();
	}
	public RubricaDTO aggiungiContatto(int rubricaId, ContattoDTO contattoDto) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return null;

	    Rubrica r = DTOConverter.daDtoAdEntity(rubrica);
	    r.addcontatto(contattoDto);
	    return DTOConverter.daEntityADto(r);
	}

	public ContattoDTO cercaContattoPerId(int rubricaId, int contattoId) {
	    return ritornaRubriche()
	            .stream()
	            .filter(r -> r.getId() == rubricaId)
	            .flatMap(r -> r.getLista().stream())
	            .filter(c -> c.getId() == contattoId)
	            .findFirst()
	            .orElse(null);
	}

	public ContattoDTO modificaContatto(int rubricaId, ContattoDTO contattoDto) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return null;

	    Rubrica r = DTOConverter.daDtoAdEntity(rubrica);
	    r.getLista().removeIf(c -> c.getId() == contattoDto.getId());
	    r.addcontatto(contattoDto);
	    return DTOConverter.daSetEntityASetDto(r.getLista())
	            .stream()
	            .filter(c -> c.getId() == contattoDto.getId())
	            .findFirst()
	            .orElse(null);
	}

	public boolean cancellaContatto(int rubricaId, int contattoId) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return false;

	    Rubrica r = DTOConverter.daDtoAdEntity(rubrica);
	    return r.getLista().removeIf(c -> c.getId() == contattoId);
	}

	public HashSet<ContattoDTO> ritornaTuttiContatti(int rubricaId) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return new HashSet<>();
	    return rubrica.getLista();
	}

	public int numeroContatti(int rubricaId) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return 0;
	    return rubrica.getLista().size();
	}

	public ContattoDTO cercaContattoPerNumero(int rubricaId, int numero) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return null;
	    return rubrica.getLista()
	            .stream()
	            .filter(c -> c.getNumero() == numero)
	            .findFirst()
	            .orElse(null);
	}

	public List<ContattoNomeNumeroDTO> contattiDiGruppo(int rubricaId, String gruppo) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return List.of();
	    return rubrica.getLista()
	            .stream()
	            .filter(c -> c.getGruppo().equalsIgnoreCase(gruppo))
	            .map(c -> new ContattoNomeNumeroDTO(c.getNome(), c.getNumero()))
	            .toList();
	}

	public long numeroContattiDiGruppo(int rubricaId, String gruppo) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return 0;
	    return rubrica.getLista()
	            .stream()
	            .filter(c -> c.getGruppo().equalsIgnoreCase(gruppo))
	            .count();
	}

	public boolean cancellaGruppo(int rubricaId, String gruppo) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return false;
	    Rubrica r = DTOConverter.daDtoAdEntity(rubrica);
	    return r.getLista().removeIf(c -> c.getGruppo().equalsIgnoreCase(gruppo));
	}

	public boolean rendiPreferito(int rubricaId, int contattoId) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return false;
	    Rubrica r = DTOConverter.daDtoAdEntity(rubrica);
	    for (Contatto c : r.getLista()) {
	        if (c.getId() == contattoId && !c.isPreferito()) {
	            c.setPreferito(true);
	            return true;
	        }
	    }
	    return false;
	}

	public List<ContattoDTO> contattiPreferiti(int rubricaId) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return List.of();
	    return rubrica.getLista()
	            .stream()
	            .filter(ContattoDTO::isPreferito)
	            .toList();
	}

	public RubricaNomeNumeroContattiDTO nomeENumeroContatti(int rubricaId) {
	    RubricaDTO rubrica = cercaPerId(rubricaId);
	    if (rubrica == null) return null;
	    return new RubricaNomeNumeroContattiDTO(rubrica.getNome(), rubrica.getLista().size());
	}

	
	
	
	
}
