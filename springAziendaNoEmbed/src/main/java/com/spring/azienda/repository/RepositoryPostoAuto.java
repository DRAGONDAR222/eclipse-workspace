package com.spring.azienda.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.spring.azienda.entity.PostoAuto;

public interface RepositoryPostoAuto extends JpaRepository<PostoAuto, Integer>{
	
	   @Query(nativeQuery = true, value = "select * from postoauto")
	    List<PostoAuto> tuttiPosti();	

	   
}
