package com.spring.azienda.mapper;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.azienda.dto.AziendaDTO;
import com.spring.azienda.dto.DatiBaseAziendaDTO;
import com.spring.azienda.dto.DatiBaseAziendaEnumeroDipendentiDTO;
import com.spring.azienda.dto.DipendenteDTO;
import com.spring.azienda.dto.IntestazioneAziendaENumeroDipendentiDTO;
import com.spring.azienda.dto.NomeCognomeDTO;
import com.spring.azienda.dto.PostoAutoDTO;
import com.spring.azienda.entity.Azienda;
import com.spring.azienda.entity.Dipendente;
import com.spring.azienda.entity.PostoAuto;
import com.spring.azienda.repository.RepositoryAzienda;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AziendaServiceImpl implements AziendaService {

	@Autowired
	RepositoryAzienda dao;
	
	
	@Override
	public void inserisciAzienda(AziendaDTO dto) {
		Azienda a = Mapper.fromAziendaDTOToAzienda(dto);
		dao.save(a);
	}

	@Override
	public AziendaDTO getAzienda(Integer id) {
		return Mapper.fromAziendaToAziendaDTO(dao.getAzienda(id));
	}

	@Override
	public DatiBaseAziendaDTO getDatiBaseAzienda(Integer id) {
	    Azienda a = dao.getAzienda(id);
	    return new DatiBaseAziendaDTO(a.getId(), a.getIntestazione(), a.getCapitaleSociale());
	}

	@Override
	public List<AziendaDTO> getTutteAziende() {
		return dao.tutteAziende().stream()
				.map(Mapper::fromAziendaToAziendaDTO)
				.toList();
	}
	
	@Override
	public IntestazioneAziendaENumeroDipendentiDTO getIntestazioneNumeroDipendentiAzienda(Integer id) {
	    Azienda a = dao.getAzienda(id);
	    int numeroDipendenti = a.getDipendenti().size();
	    return new IntestazioneAziendaENumeroDipendentiDTO(a.getIntestazione(), numeroDipendenti);
	}

	@Override
	public DatiBaseAziendaEnumeroDipendentiDTO getDatiBaseAziendaNumeroDipendenti(Integer id) {
	    Azienda a = dao.getAzienda(id);
	    int numeroDipendenti = a.getDipendenti().size();
	    return new DatiBaseAziendaEnumeroDipendentiDTO(a.getId(),
	                                                    a.getIntestazione(),
	                                                    a.getCapitaleSociale(),
	                                                    numeroDipendenti);
	}

	@Override
	public AziendaDTO modificaCapitaleAzienda(Integer id,Double capitale) {
		Azienda a = dao.getAzienda(id);
		a.setCapitaleSociale(capitale);
		return Mapper.fromAziendaToAziendaDTO(a);
	}

	@Override
	public AziendaDTO modificaIntestazioneAzienda(Integer id, String intestazione) {
		Azienda a = dao.getAzienda(id);
		a.setIntestazione(intestazione);
		return Mapper.fromAziendaToAziendaDTO(a);
	}

	@Override
	public void CancellaAziendaSenzaDipendenti(Integer id) {
		Azienda a = dao.getAzienda(id);
		if (a.getDipendenti().isEmpty()){
			dao.delete(a);
		}
	}

	@Override
	public void inserisciDipendente(Integer id,DipendenteDTO dto) {
		Dipendente d = Mapper.fromDipendenteDTOToDipendente(dto);
		Azienda a = dao.getAzienda(id);
		a.getDipendenti().add(d);
	}

	@Override
	public void inserisciDipendenteConPostoAuto(Integer id,DipendenteDTO dto, PostoAutoDTO p) {
		Dipendente d = Mapper.fromDipendenteDTOToDipendente(dto);
		d.setPostoAuto(Mapper.fromPostoAutoDTOToPostoAuto(p));
		Azienda a = dao.getAzienda(id);
		a.getDipendenti().add(d);
	}

	@Override
	public List<DipendenteDTO> getTuttiDipendenti(Integer id) {
		Azienda a = dao.getAzienda(id);
		return a.getDipendenti().stream()
								.map(Mapper::fromDipendenteToDipendenteDTO)
								.toList();
	}
	
	@Override
	public List<NomeCognomeDTO> getTuttiNomiCognomi(Integer id){
		Azienda a = dao.getAzienda(id);
		return a.getDipendenti().stream()
				.map(d -> new NomeCognomeDTO(d.getNome(), d.getCognome()))
				.toList();
	}

	@Override
	public List<DipendenteDTO> getTuttiDipendentiConSalario(Integer id, Double salario) {
		return dao.getTuttiDipendentiConSalario(id, salario).stream()
															.map(Mapper::fromDipendenteToDipendenteDTO)
															.toList();
	}

	@Override
	public DipendenteDTO cancellaDipendente(Integer id, Integer mat) {
		Azienda a = dao.getAzienda(id);
		Dipendente d = dao.getDipendente(mat);
		a.getDipendenti().remove(d);
		return Mapper.fromDipendenteToDipendenteDTO(d);
	}

	@Override
	public NomeCognomeDTO cancellaDipendenteRitornaNomeCognome(Integer id, Integer mat) {
		Azienda a = dao.getAzienda(id);
		Dipendente d = dao.getDipendente(mat);
		a.getDipendenti().remove(d);
		return new NomeCognomeDTO(d.getNome(),d.getCognome());
	}

	@Override
	public void spostaDipendente(Integer id1, Integer id2, Integer mat) {
		Azienda a1 = dao.getAzienda(id1);
		Azienda a2 = dao.getAzienda(id2);
		Dipendente d = dao.getDipendente(mat);
		a1.getDipendenti().remove(d);
		a2.getDipendenti().add(d);
	}

	@Override
	public DipendenteDTO modificaSalario(Double salario, Integer mat) {
		Dipendente d = dao.getDipendente(mat);
		d.setSalario(salario);
		return Mapper.fromDipendenteToDipendenteDTO(d);
	}

	@Override
	public DipendenteDTO modificaSalario(PostoAutoDTO p, Integer mat) {
		Dipendente d = dao.getDipendente(mat);
		d.setPostoAuto(Mapper.fromPostoAutoDTOToPostoAuto(p));
		return Mapper.fromDipendenteToDipendenteDTO(d);
	}

	@Override
	public Optional<PostoAutoDTO> getPostoAutoFromDipendente(Integer mat) {
	    Dipendente d = dao.getDipendente(mat);
	    PostoAuto p = d.getPostoAuto();
	    return Optional.ofNullable(p != null ? Mapper.fromPostoAutoToPostoAutoDTO(p) : null);	 
	}
	
	
	

}
