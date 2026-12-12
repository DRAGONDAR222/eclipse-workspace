package com.spring.apprubrica.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.apprubrica.entity.Contatto;

@Repository
public interface ContattoRepository extends JpaRepository<Contatto, Integer> {
	// Repository JPA dei contatti: usa i metodi CRUD di JpaRepository.
	// Le ricerche e i conteggi sono svolti nel service con semplici cicli.
}
