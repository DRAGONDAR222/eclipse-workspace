package com.spring.impiegati.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.spring.impiegati.entity.Impiegato;


public interface DAOImpiegato extends JpaRepository<Impiegato, Integer> {

	@Query(nativeQuery = true, value = "select * from impiegato where impiegato.dataassunzione > :d and impiegato.salario = (select max(salario) from impiegato)")
	public Impiegato getRiccoPostData(Date d);
	
	@Query(nativeQuery = true, value = "select * from impiegato i order by i.cognome asc")
	public List<Impiegato> getOrdinatiCognome();
	
	@Query(nativeQuery= true, value= "select * from impiegato i where i.dataassunzione = (select min(dataassunzione) from impiegato)")
	public Impiegato getImpiegatoPiuDatato();
}
