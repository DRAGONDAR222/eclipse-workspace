package com.spring.ripassojpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.ripassojpa.entity.Autore;

@Repository
public interface AutoreRepository extends JpaRepository<Autore, Integer> {
	// Repository JPA degli autori: fornisce CRUD e query derivate.
	// Il service dei libri lo usa per verificare l'esistenza dell'autore.
}
