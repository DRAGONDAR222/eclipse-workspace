package it.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.demo.entity.ContoCorrente;

public interface ContoCorrenteDAO extends JpaRepository<ContoCorrente, Integer> {

}
