package com.spring.azienda.mapper;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.azienda.dto.PostoAutoDTO;
import com.spring.azienda.entity.PostoAuto;
import com.spring.azienda.repository.RepositoryPostoAuto;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class PostoAutoServiceImpl implements PostoAutoService {

	@Autowired
	RepositoryPostoAuto dao;
	
	@Override
	public void inserisciPostoAuto(PostoAutoDTO dto) {
		PostoAuto p  = Mapper.fromPostoAutoDTOToPostoAuto(dto);
		dao.save(p);

	}

	@Override
	public List<PostoAutoDTO> getTutti() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PostoAutoDTO getPostoAuto(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PostoAutoDTO CancellaPostoAuto(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
