package it.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.demo.entity.Movimento;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface MovimentoDAO extends JpaRepository<Movimento, Integer> {

}
