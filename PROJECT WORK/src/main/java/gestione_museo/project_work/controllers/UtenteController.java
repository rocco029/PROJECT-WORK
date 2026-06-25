package gestione_museo.project_work.controllers;


import gestione_museo.project_work.dto.UtenteRequestDTO;
import gestione_museo.project_work.dto.UtenteResponseDTO;
import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.services.UtentiService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/utenti")
public class UtenteController {

    @Autowired
    private UtentiService service;


    // STAMPA TUTTI GLI UTENTI
    @GetMapping()
    public List<UtenteResponseDTO> getAll(){
        return service.getAll();
    }


    // INSERISCI UTENTE
    @PostMapping()
    public UtenteResponseDTO create (@Valid @RequestBody UtenteRequestDTO dto){
        return service.save(dto);

    }

    // ELIMINA UTENTE
    @DeleteMapping("/{id}")
    public void deleteUtente(@Valid @PathVariable Long id){
        service.delete(id);
    }


    // MODIFICA UTENTE
    @PutMapping("/{id}")
    public UtenteResponseDTO updateUtente (@Valid @PathVariable Long id, @RequestBody UtenteRequestDTO dto){

        return service.modica( id, dto);

    }

    // TROVARE UN UTENTE TRAMITE ID
    @GetMapping("/{id}")
    public UtenteResponseDTO getUtenteById(@Valid @PathVariable Long id){
        return service.findById(id);
    }

    // TROVARE UN UTENTE TRAMITE EMAIL
    @GetMapping("/email")
    public UtenteResponseDTO getUtenteByEmail(@Valid @RequestParam String email){
        return service.getByEmail(email);
    }
}
