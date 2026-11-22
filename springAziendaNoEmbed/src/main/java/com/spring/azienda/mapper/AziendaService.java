package com.spring.azienda.mapper;

import java.util.List;
import java.util.Optional;

import com.spring.azienda.dto.AziendaDTO;
import com.spring.azienda.dto.DatiBaseAziendaDTO;
import com.spring.azienda.dto.DatiBaseAziendaEnumeroDipendentiDTO;
import com.spring.azienda.dto.DipendenteDTO;
import com.spring.azienda.dto.IntestazioneAziendaENumeroDipendentiDTO;
import com.spring.azienda.dto.NomeCognomeDTO;
import com.spring.azienda.dto.PostoAutoDTO;

public interface AziendaService {
	

	public abstract void inserisciAzienda(AziendaDTO a);
	
	public abstract AziendaDTO getAzienda(Integer id);
	
	public abstract DatiBaseAziendaDTO getDatiBaseAzienda(Integer id);
	
	public abstract List<AziendaDTO> getTutteAziende();
	
	public abstract IntestazioneAziendaENumeroDipendentiDTO getIntestazioneNumeroDipendentiAzienda(Integer id);
	
	public abstract DatiBaseAziendaEnumeroDipendentiDTO getDatiBaseAziendaNumeroDipendenti(Integer id);
	
	public abstract AziendaDTO modificaCapitaleAzienda(Integer id, Double capitale);
	
	public abstract AziendaDTO modificaIntestazioneAzienda(Integer id, String intestazione);
	
	public abstract void CancellaAziendaSenzaDipendenti(Integer id);
	
	public abstract void inserisciDipendente(Integer id,DipendenteDTO d);
	
	public abstract void inserisciDipendenteConPostoAuto(Integer id,DipendenteDTO d, PostoAutoDTO p);
	
	public abstract List<DipendenteDTO> getTuttiDipendenti(Integer id);
	
	public abstract List<NomeCognomeDTO> getTuttiNomiCognomi(Integer id);
	
	public abstract List<DipendenteDTO> getTuttiDipendentiConSalario(Integer id, Double salario);
	
	public abstract DipendenteDTO cancellaDipendente(Integer id,Integer mat);
	
	public abstract NomeCognomeDTO cancellaDipendenteRitornaNomeCognome(Integer id,Integer mat);
	
	public abstract void spostaDipendente(Integer id1,Integer id2,Integer mat);

	public abstract DipendenteDTO modificaSalario(Double salario, Integer mat);
	
	public abstract DipendenteDTO modificaSalario(PostoAutoDTO p, Integer mat);
	
	public abstract Optional<PostoAutoDTO> getPostoAutoFromDipendente(Integer mat);
}
