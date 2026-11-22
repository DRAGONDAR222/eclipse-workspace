package com.spring.impiegati.mapper;

import java.util.Date;
import java.util.List;

import com.spring.impiegati.dto.ImpiegatoDTO;
import com.spring.impiegati.dto.NomeCognomeDTO;

public interface ImpiegatoService {

	public void assumi(ImpiegatoDTO dto);
	
	public ImpiegatoDTO cercaPerMatricola(Integer m);
	
	public List<ImpiegatoDTO> visualizzaTutti();
	
	public ImpiegatoDTO cancella(Integer m);
	
	public ImpiegatoDTO modificaSalario(Integer m, Double s);
	
	public NomeCognomeDTO cancellaRitornaNomeCognome(Integer m);
	
	public List<NomeCognomeDTO> visualizzaNominativi();
	
	public Double totaleSalari();
	
	public List<ImpiegatoDTO> visualizzaOrdinatiPerCognome();
	
	public ImpiegatoDTO cercaPiuDatato();
	
	public ImpiegatoDTO cercaConMaggioreSalarioPostData(Date date);
	
}
