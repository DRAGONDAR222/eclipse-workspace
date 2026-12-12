package com.spring.ripassojpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.ripassojpa.entity.Libro;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Integer> {
	// Repository JPA dei libri: fornisce CRUD e query derivate.
	// Sostituisce il DAO in memoria della versione base di RIPASSO.

	boolean existsByAutore_Id(Integer autoreId);
	// Verifica se esiste almeno un libro collegato all'autore indicato.
	// Usato dal service per impedire la cancellazione di autori in uso.
}
