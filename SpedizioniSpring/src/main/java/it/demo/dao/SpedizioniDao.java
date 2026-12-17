package it.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.demo.entity.Spedizione;

@Repository
public interface SpedizioniDao extends JpaRepository<Spedizione, Integer> {

}
