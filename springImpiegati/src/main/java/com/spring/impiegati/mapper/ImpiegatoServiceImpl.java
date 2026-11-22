package com.spring.impiegati.mapper;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.impiegati.dto.ImpiegatoDTO;
import com.spring.impiegati.dto.NomeCognomeDTO;
import com.spring.impiegati.entity.Impiegato;
import com.spring.impiegati.repository.DAOImpiegato;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ImpiegatoServiceImpl implements ImpiegatoService {

	@Autowired
	private DAOImpiegato dao;
	
	@Override
	public void assumi(ImpiegatoDTO dto) {
		dao.save(Mapper.fromImpiegatoDTOToImpiegato(dto));
	}

	@Override
	public ImpiegatoDTO cercaPerMatricola(Integer m) {
		Optional<Impiegato> opt = dao.findById(m);
		if(opt.isPresent()) {
			Impiegato trovato = opt.get();
			return Mapper.fromImpiegatoToImpiegatoDTO(trovato);
		}
		return null;
	}

	@Override
	public List<ImpiegatoDTO> visualizzaTutti() {
		return dao.findAll().stream()
				.map(Mapper::fromImpiegatoToImpiegatoDTO)
				.toList();
	}

	@Override
	public ImpiegatoDTO cancella(Integer m) {
		 Optional<Impiegato> opt = dao.findById(m);
			if(opt.isPresent()) {
				Impiegato trovato = opt.get();
				dao.deleteById(m);
				return Mapper.fromImpiegatoToImpiegatoDTO(trovato);
			}
		 return null;
	}

	@Override
	public ImpiegatoDTO modificaSalario(Integer m, Double s) {
		 Optional<Impiegato> opt = dao.findById(m);
			if(opt.isPresent()) {
				Impiegato trovato = opt.get();
				trovato.setSalario(s);
				return Mapper.fromImpiegatoToImpiegatoDTO(trovato);
			}
		return null;
	}

	@Override
	public NomeCognomeDTO cancellaRitornaNomeCognome(Integer m) {
		 Optional<Impiegato> opt = dao.findById(m);
			if(opt.isPresent()) {
				Impiegato trovato = opt.get();
				return new NomeCognomeDTO(trovato.getNome(),trovato.getCognome());
			}
		return null;
	}

	@Override
	public List<NomeCognomeDTO> visualizzaNominativi() {
		return dao.findAll().stream()
	            .map(impiegato -> new NomeCognomeDTO(
	                    impiegato.getNome(),
	                    impiegato.getCognome()
	            ))
	            .toList();
	}

	@Override
	public Double totaleSalari() {
		return dao.findAll().stream()
		        .map(Impiegato::getSalario)
		        .reduce(0.00, Double::sum);
	}

	@Override
	public List<ImpiegatoDTO> visualizzaOrdinatiPerCognome() {
	    return dao.getOrdinatiCognome().stream()
	            .map(Mapper::fromImpiegatoToImpiegatoDTO)
	            .toList();
	}


	@Override
	public ImpiegatoDTO cercaPiuDatato() {
	    return Mapper.fromImpiegatoToImpiegatoDTO(dao.getImpiegatoPiuDatato());	            
	}

	@Override
	public ImpiegatoDTO cercaConMaggioreSalarioPostData(Date date) {
		return Mapper.fromImpiegatoToImpiegatoDTO(dao.getRiccoPostData(date));
	}

}
