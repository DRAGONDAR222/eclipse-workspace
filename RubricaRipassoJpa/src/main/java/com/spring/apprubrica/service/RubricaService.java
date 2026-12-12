package com.spring.apprubrica.service;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.apprubrica.dao.RubricaRepository;
import com.spring.apprubrica.dto.IntestazioneRubricaDTO;
import com.spring.apprubrica.dto.ProprietariRubricheDTO;
import com.spring.apprubrica.dto.ProprietarioNumeroContattiDTO;
import com.spring.apprubrica.dto.RubricaDTO;
import com.spring.apprubrica.dto.RubricaPiuVecchiaDTO;
import com.spring.apprubrica.entity.Rubrica;
import com.spring.apprubrica.exception.DatiNonValidiException;
import com.spring.apprubrica.exception.RubricaNotFoundException;
import com.spring.apprubrica.mapper.RubricaMapper;

@Service
public class RubricaService implements InterfaceRubricaService {
	// Implementa la logica di business delle rubriche.
	// Usa solo i metodi CRUD di JpaRepository e semplici cicli Java.

	@Autowired
	private RubricaRepository rubricaRepository;

	@Override
	public RubricaDTO registra(RubricaDTO dto) {
		// Valida i dati della rubrica ricevuti dal controller.
		// Converte in entità, salva e restituisce il DTO creato.
		valida(dto);
		return RubricaMapper.toDTO(rubricaRepository.save(RubricaMapper.toEntity(dto)));
	}

	@Override
	public List<RubricaDTO> elenco() {
		// Recupera dal repository tutte le entità Rubrica.
		// Converte ogni entità in DTO con i relativi contatti.
		List<Rubrica> rubriche = rubricaRepository.findAll();
		List<RubricaDTO> risultato = new ArrayList<>();
		for (Rubrica rubrica : rubriche) {
			risultato.add(RubricaMapper.toDTO(rubrica));
		}
		return risultato;
	}

	@Override
	public RubricaDTO cerca(Integer id) {
		// Recupera l'entità tramite il metodo privato trova.
		// Converte l'entità trovata in DTO per il controller.
		return RubricaMapper.toDTO(trova(id));
	}

	@Override
	public RubricaDTO cancella(Integer id) {
		// Verifica che la rubrica esista e prepara il DTO di risposta.
		// Elimina l'entità: il cascade rimuove anche i suoi contatti.
		Rubrica rubrica = trova(id);
		RubricaDTO dto = RubricaMapper.toDTO(rubrica);
		rubricaRepository.delete(rubrica);
		return dto;
	}

	@Override
	public IntestazioneRubricaDTO intestazione(Integer id) {
		// Recupera la rubrica indicata tramite il metodo privato trova.
		// Restituisce solo proprietario e anno di creazione.
		Rubrica rubrica = trova(id);
		return new IntestazioneRubricaDTO(rubrica.getNomeProprietario(), rubrica.getAnnoCreazione());
	}

	@Override
	public RubricaDTO modificaProprietario(Integer id, String nomeProprietario) {
		// Verifica che la rubrica esista e che il nome sia valido.
		// Aggiorna il proprietario, salva e restituisce il DTO.
		Rubrica rubrica = trova(id);
		validaNomeProprietario(nomeProprietario);
		rubrica.setNomeProprietario(nomeProprietario);
		return RubricaMapper.toDTO(rubricaRepository.save(rubrica));
	}

	@Override
	public RubricaDTO modificaAnno(Integer id, Integer annoCreazione) {
		// Verifica che la rubrica esista e che l'anno sia valido.
		// Aggiorna l'anno, salva e restituisce il DTO.
		Rubrica rubrica = trova(id);
		validaAnno(annoCreazione);
		rubrica.setAnnoCreazione(annoCreazione);
		return RubricaMapper.toDTO(rubricaRepository.save(rubrica));
	}

	@Override
	public ProprietariRubricheDTO proprietari() {
		// Recupera tutte le rubriche e legge il nome del proprietario.
		// Restituisce la lista insieme al numero totale di rubriche.
		List<Rubrica> rubriche = rubricaRepository.findAll();
		List<String> nomi = new ArrayList<>();
		for (Rubrica rubrica : rubriche) {
			nomi.add(rubrica.getNomeProprietario());
		}
		return new ProprietariRubricheDTO(nomi, nomi.size());
	}

	@Override
	public RubricaPiuVecchiaDTO piuVecchia() {
		// Scorre tutte le rubriche cercando l'anno di creazione minore.
		// Lancia 404 se non esiste nessuna rubrica.
		List<Rubrica> rubriche = rubricaRepository.findAll();
		Rubrica piuVecchia = null;
		for (Rubrica rubrica : rubriche) {
			if (rubrica.getAnnoCreazione() == null) {
				continue;
			}
			if (piuVecchia == null || rubrica.getAnnoCreazione() < piuVecchia.getAnnoCreazione()) {
				piuVecchia = rubrica;
			}
		}
		if (piuVecchia == null) {
			throw new RubricaNotFoundException("Nessuna rubrica presente");
		}
		return new RubricaPiuVecchiaDTO(piuVecchia.getNomeProprietario(), piuVecchia.getAnnoCreazione());
	}

	@Override
	public List<Integer> anniCreazione() {
		// Raccoglie gli anni in un TreeSet per ordinarli e togliere i duplicati.
		// Converte poi il set in una lista da restituire al controller.
		TreeSet<Integer> anni = new TreeSet<>();
		for (Rubrica rubrica : rubricaRepository.findAll()) {
			if (rubrica.getAnnoCreazione() != null) {
				anni.add(rubrica.getAnnoCreazione());
			}
		}
		return new ArrayList<>(anni);
	}

	@Override
	public ProprietarioNumeroContattiDTO proprietarioNumeroContatti(Integer id) {
		// Verifica che la rubrica esista e legge la sua lista di contatti.
		// Restituisce proprietario e dimensione della lista in un DTO.
		Rubrica rubrica = trova(id);
		return new ProprietarioNumeroContattiDTO(rubrica.getNomeProprietario(), rubrica.getContatti().size());
	}

	private Rubrica trova(Integer id) {
		// Cerca la rubrica nel database tramite findById.
		// Lancia RubricaNotFoundException (404) se non esiste.
		Rubrica rubrica = rubricaRepository.findById(id).orElse(null);
		if (rubrica == null) {
			throw new RubricaNotFoundException("Rubrica con id " + id + " non trovata");
		}
		return rubrica;
	}

	private void valida(RubricaDTO dto) {
		// Controlla nome proprietario e anno di creazione.
		// Se uno dei due non è valido lancia DatiNonValidiException (400).
		validaNomeProprietario(dto.getNomeProprietario());
		validaAnno(dto.getAnnoCreazione());
	}

	private void validaNomeProprietario(String nomeProprietario) {
		// Controlla che il nome del proprietario sia presente.
		// Se manca lancia DatiNonValidiException (400).
		if (nomeProprietario == null || nomeProprietario.isBlank()) {
			throw new DatiNonValidiException("Il nome del proprietario e' obbligatorio");
		}
	}

	private void validaAnno(Integer annoCreazione) {
		// Controlla che l'anno di creazione sia presente e positivo.
		// Se non lo è lancia DatiNonValidiException (400).
		if (annoCreazione == null || annoCreazione <= 0) {
			throw new DatiNonValidiException("L'anno di creazione deve essere positivo");
		}
	}
}
