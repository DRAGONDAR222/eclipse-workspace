package it.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.demo.entity.Universita;

@Repository
public interface UniversitaRepository extends JpaRepository<Universita, Integer> {

}
