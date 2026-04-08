package com.spring.azienda.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.spring.azienda.entity.Azienda;
import com.spring.azienda.entity.Dipendente;

@Repository
public interface RepositoryAzienda extends JpaRepository<Azienda, Integer> {

    @Query(nativeQuery = true, value = "select * from azienda where id = :id")
    Azienda getAzienda(@Param("id") Integer id);

    @Query(nativeQuery = true, value = "select * from azienda")
    List<Azienda> tutteAziende();

    @Query(nativeQuery = true, value = "select * from dipendente where matricola = :mat")
    Dipendente getDipendente(@Param("mat") Integer mat);
    
    @Query(nativeQuery = true,value = "select * from dipendente d where d.salario = :salario and d.fk_azienda = :id")
    List<Dipendente> getTuttiDipendentiConSalario(Integer id, Double salario);
}