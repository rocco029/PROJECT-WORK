package gestione_museo.project_work.repository;

import gestione_museo.project_work.models.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {

List<Evento> findByCategoria(String categoria);

List<Evento> findByDataEventoAfter(LocalDate dataEvento);

List<Evento> findByTitoloContainingIgnoreCase(String titolo);



}
