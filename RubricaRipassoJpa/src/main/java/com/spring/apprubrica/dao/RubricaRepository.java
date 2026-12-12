package com.spring.apprubrica.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.apprubrica.entity.Rubrica;

@Repository
public interface RubricaRepository extends JpaRepository<Rubrica, Integer> {
	// Repository JPA delle rubriche: usa i metodi CRUD di JpaRepository.
	// Le ricerche e i conteggi sono svolti nel service con semplici cicli.
}
