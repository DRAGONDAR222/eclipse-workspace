package it.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.demo.entity.Indirizzo;
import jakarta.transaction.Transactional;


@Repository
@Transactional
public interface IndirizzoDAO extends JpaRepository<Indirizzo, Integer> {

}
