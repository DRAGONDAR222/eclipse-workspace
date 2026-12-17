package it.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import it.demo.dto.RiepilogoDestinazioneDTO;
import it.demo.entity.Destinazione;

@Repository
public interface DestinazioneDao extends JpaRepository<Destinazione, Integer> {

	@Query(value = """
	        SELECT d.denominazione AS denominazione,
	        COUNT(DISTINCT s.id) AS "numeroSpedizioniChiuse",
	        SUM(c.peso_gr) AS "pesoTotale"
			FROM destinazione d
			JOIN spedizione s ON s.destinazione_id = d.id
			JOIN collo c ON c.spedizione_id = s.id
			WHERE s.stato = 'chiusa'
			GROUP BY d.id, d.denominazione
			ORDER BY "pesoTotale" DESC, d.denominazione ASC
	        """, nativeQuery = true)
	List<RiepilogoDestinazioneDTO> riepilogoSpedizioni();
}
