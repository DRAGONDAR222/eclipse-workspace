package com.spring.rubrica.service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.spring.rubrica.dao.RubricaDAO;
import com.spring.rubrica.entities.NomiENumeroProprietariRubricheDTO;
import com.spring.rubrica.entities.Rubrica;
import com.spring.rubrica.entities.RubricaDTO;
import com.spring.rubrica.entities.RubricaNomeAnnoDTO;

public class RubricaService {

	private RubricaDAO dao = new RubricaDAO();
	
	public boolean registra(RubricaDTO rubrica) {
		return dao.insert(DTOConverter.daDtoAdEntity(rubrica));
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
	
	
	
	
	
}
