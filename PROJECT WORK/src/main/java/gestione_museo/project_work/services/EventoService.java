package gestione_museo.project_work.services;


import gestione_museo.project_work.dto.EventoRequestDTO;
import gestione_museo.project_work.dto.EventoResponseDTO;
import gestione_museo.project_work.exception.NotFoundException;
import gestione_museo.project_work.models.Evento;
import gestione_museo.project_work.repository.EventoRepository;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository repo;



    //STAMPARE TUTTI GLI EVENTI
    public List<EventoResponseDTO> getAll(){
        return repo.findAll().stream()
                .filter(e -> e.getPostiDisponibili() > 0)
                .map(e -> new EventoResponseDTO(
                        e.getId(),
                        e.getTitolo(),
                        e.getDescrizione(),
                        e.getDataEvento(),
                        e.getLuogoEvento(),
                        e.getPostiDisponibili(),
                        e.getCategoria()
                ))
                .toList();
    }

    //SALVARE
    public EventoResponseDTO save(EventoRequestDTO dto){

        Evento e = new Evento();
        e.setTitolo(dto.getTitolo());
        e.setDescrizione(dto.getDescrizione());
        e.setDataEvento(dto.getDataEvento());
        e.setLuogoEvento(dto.getLuogoEvento());
        e.setPostiDisponibili(dto.getPostiDisponibili());
        e.setCategoria(dto.getCategoria());

        Evento saved = repo.save(e);

        return toDTO(saved);

    }

    //MODIFICA
    public EventoResponseDTO modifica(Long id, @NotNull EventoRequestDTO dto){


        Evento e = repo.findById(id).orElseThrow(() -> new NotFoundException("Evento non trovato"));

        e.setTitolo(dto.getTitolo());
        e.setDescrizione(dto.getDescrizione());
        e.setDataEvento(dto.getDataEvento());
        e.setLuogoEvento(dto.getLuogoEvento());
        e.setPostiDisponibili(dto.getPostiDisponibili());
        e.setCategoria(dto.getCategoria());

        Evento updated = repo.save(e);
        return toDTO(updated);
    }

    //ELIMINA
    public void delete(Long id) {

        Evento e = repo.findById(id).orElseThrow(() -> new NotFoundException("Evento non trovato"));
        repo.delete(e);
    }


    // STAMPA EVENTO PER ID
    public EventoResponseDTO getById(Long id){
        Evento e = repo.findById(id).orElseThrow(() -> new NotFoundException("Evento non trovato"));
        return toDTO(e);
    }

    // STAMPA EVENTO PER CATEGORIA
    public List<EventoResponseDTO> getByCategoria(String categoria){
        return repo.findByCategoria(categoria).stream().map(this::toDTO).toList();
    }

    //STAMPA EVENTO PER TEMPO FUTURO
    public List<EventoResponseDTO> getEventiFuturi() {
        return repo.findByDataEventoAfter(LocalDate.now()).stream().map(this::toDTO).toList();
    }

    //RICERCA PER NOME
    public List<EventoResponseDTO> getByTitolo(String titolo){
        return repo.findByTitoloContainingIgnoreCase(titolo).stream().map(this::toDTO).toList();
    }


    private EventoResponseDTO toDTO(Evento e){
        return new EventoResponseDTO(
                e.getId(),
                e.getTitolo(),
                e.getDescrizione(),
                e.getDataEvento(),
                e.getLuogoEvento(),
                e.getPostiDisponibili(),
                e.getCategoria()
        );
    }

}
