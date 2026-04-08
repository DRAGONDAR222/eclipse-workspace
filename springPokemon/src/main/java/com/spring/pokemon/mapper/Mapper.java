package com.spring.pokemon.mapper;

import com.spring.pokemon.dto.PokemonDTO;
import com.spring.pokemon.entity.Pokemon;

public class Mapper {

	public static Pokemon fromPokemonDTOToPokemon(PokemonDTO dto) {
		return new Pokemon(dto.getId(),dto.getNome(),dto.getTipo());
	}
	
	
	public static PokemonDTO fromPokemonToPokemonDTO(Pokemon p) {
		return new PokemonDTO(p.getId(),p.getNome(),p.getTipo());
	}
}
