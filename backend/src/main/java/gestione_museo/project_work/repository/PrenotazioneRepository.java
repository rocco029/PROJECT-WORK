package gestione_museo.project_work.repository;

import gestione_museo.project_work.dto.PrenotazioneResponseDTO;
import gestione_museo.project_work.models.Prenotazione;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {

    boolean existsByUtenteIdAndEventoId(long idUtente, long idEvento);

    List<Prenotazione> findByUtenteId(Long id);


    @Query("""
    SELECT p.evento.titolo, COUNT(p)
    FROM Prenotazione p
    JOIN p.evento e
    GROUP BY e.titolo
    ORDER BY COUNT(p) DESC
""")
    List<Object[]> findEventiOrdinatiPerPrenotazioni();


    @Query("""
    SELECT p.evento.titolo, COUNT(p)
    FROM Prenotazione p
    GROUP BY p.evento.titolo
    ORDER BY COUNT(p) DESC
""")
    List<Object[]> getPrenotazioniPerEvento();


    @Query("""
    SELECT p.evento.titolo, COUNT(p)
    FROM Prenotazione p
    GROUP BY p.evento.titolo
    ORDER BY COUNT(p) DESC
""")
    List<Object[]> findPrenotazioniPerEvento();


    @Query("""
    SELECT p
    FROM Prenotazione p
    ORDER BY p.dataPrenotazione DESC
""")
    List<Prenotazione> findUltimePrenotazioni(Pageable pageable);


    @Query("""
    SELECT p.evento, p.utente, p.dataPrenotazione
    FROM Prenotazione p
    WHERE p.dataPrenotazione = (
        SELECT MAX(p2.dataPrenotazione)
        FROM Prenotazione p2
        WHERE p2.evento = p.evento
    )
    ORDER BY p.dataPrenotazione DESC
""")
    List<Object[]> findEventiConUltimaPrenotazione();
}