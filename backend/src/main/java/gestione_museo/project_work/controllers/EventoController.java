package gestione_museo.project_work.controllers;


import gestione_museo.project_work.dto.EventoRequestDTO;
import gestione_museo.project_work.dto.EventoResponseDTO;
import gestione_museo.project_work.models.Evento;
import gestione_museo.project_work.services.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/eventi")
public class EventoController {

    @Autowired
    private EventoService service;


    //MOSTRA TUTTI GLI EVENTI
    @GetMapping()
    public List<EventoResponseDTO> lista() {
        return service.getAll();
    }

    //INSERISCI EVENTO
    @PostMapping()
    public EventoResponseDTO save(@RequestBody EventoRequestDTO dto){
        return service.save(dto);
    }

    //MODIFICA EVENTO
    @PutMapping("/{id}")
    public EventoResponseDTO update(@PathVariable Long id,@RequestBody EventoRequestDTO dto){
        return service.modifica(id,dto);
    }

    //ELIMINA EVENTO
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
         service.delete(id);
    }

    // MOSTRA EVENTO BY ID
    @GetMapping("/{id}")
    public EventoResponseDTO findById(@PathVariable Long id){

        return service.getById(id);
    }


    //MOSTRA EVENTO BY CATEGORIA
    @GetMapping("/categoria/{categoria}")
    public List<EventoResponseDTO> findByCategoria(@PathVariable String categoria){
        return service.getByCategoria(categoria);
    }

    //MOSTRA EVENTI FUTURI
    @GetMapping("/ProssimiEventi")
    public List<EventoResponseDTO> findByDataEventoAfter() {
        return service.getEventiFuturi();
    }


    //RICERCA PER NOME

    @GetMapping("/nome/{titolo}")
    public List<EventoResponseDTO> findByTitolo (@PathVariable String titolo){
        return service.getByTitolo(titolo);
    }


}
