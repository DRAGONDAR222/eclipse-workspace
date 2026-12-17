package it.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import it.demo.dao.UniversitaRepository;
import it.demo.dto.UniversitaDto;
import it.demo.entity.Universita;
import it.demo.exception.UniversitaNotFoundException;
import it.demo.mapper.UniversitaMapper;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class UniversitaServiceImpl implements UniversitaService {

	@Autowired
	private UniversitaRepository universitaRepository;
	
	@Override
	public UniversitaDto registra(UniversitaDto dto) {
		return UniversitaMapper.toDto(universitaRepository.save(UniversitaMapper.toEntity(dto)));
	}

	@Override
	public UniversitaDto cerca(Integer UniversitaId) {
		
		return UniversitaMapper.toDto(trova(UniversitaId));
	}

	@Override
	public List<UniversitaDto> elenco() {
		return universitaRepository.findAll().stream()
				.map(UniversitaMapper::toDto).toList();
	}

	@Override
	public UniversitaDto modifica(Integer UniversitaId, UniversitaDto dto) {
		   Universita universita = trova(UniversitaId);
		    universita.setNome(dto.getNome());
		    return UniversitaMapper.toDto(universitaRepository.save(universita));
	}

	@Override
	public UniversitaDto cancella(Integer UniversitaId) {
	    Universita universita = trova(UniversitaId);
	    UniversitaDto dto = UniversitaMapper.toDto(universita);
	    universitaRepository.delete(universita);
	    return dto;
	}
	
	
	private Universita trova(Integer id) {
		Universita universita = universitaRepository.findById(id).orElse(null);
		if (universita == null) {
			throw new UniversitaNotFoundException("Universita con id " + id +" non trovata");
		}
		return universita;
	}

}
