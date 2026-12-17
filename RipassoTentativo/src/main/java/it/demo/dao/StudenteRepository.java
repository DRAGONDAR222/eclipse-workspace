package it.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.demo.entity.Studente;

@Repository
public interface StudenteRepository extends JpaRepository<Studente, Integer> {

}
