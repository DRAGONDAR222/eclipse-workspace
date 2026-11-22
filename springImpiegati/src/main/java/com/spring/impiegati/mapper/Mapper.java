package com.spring.impiegati.mapper;

import com.spring.impiegati.dto.ImpiegatoDTO;
import com.spring.impiegati.entity.Impiegato;

public class Mapper {

	public static Impiegato fromImpiegatoDTOToImpiegato(ImpiegatoDTO dto) {
		return new Impiegato(dto.getNome(),dto.getCognome(),dto.getMatricola(),dto.getSalario(),dto.getDataAssunzione());
	}
	
	public static ImpiegatoDTO fromImpiegatoToImpiegatoDTO(Impiegato i) {
		return new ImpiegatoDTO(i.getNome(),i.getCognome(),i.getMatricola(),i.getSalario(),i.getDataAssunzione());
	}
}
