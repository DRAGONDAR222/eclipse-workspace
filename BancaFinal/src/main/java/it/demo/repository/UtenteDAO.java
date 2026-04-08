package it.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.demo.entity.Utente;
import jakarta.transaction.Transactional;


@Repository
@Transactional
public interface UtenteDAO extends JpaRepository<Utente, Integer> {
}
