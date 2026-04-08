package com.spring.azienda.mapper;

import java.util.List;

import com.spring.azienda.dto.PostoAutoDTO;

public interface PostoAutoService {

	public abstract void inserisciPostoAuto(PostoAutoDTO p);
	
	public abstract List<PostoAutoDTO> getTutti();
	
	public abstract PostoAutoDTO getPostoAuto(Integer id);
	
	public abstract PostoAutoDTO CancellaPostoAuto (Integer id);
}
