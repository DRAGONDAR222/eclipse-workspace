package com.spring.pokemon.service;

import com.spring.pokemon.dto.PokemonDTO;

public interface PokemonService {

	public void registra (PokemonDTO dto);
	public PokemonDTO cercaPerId(int id);
}
