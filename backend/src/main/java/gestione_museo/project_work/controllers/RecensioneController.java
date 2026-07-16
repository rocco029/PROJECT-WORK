package gestione_museo.project_work.controllers;


import gestione_museo.project_work.dto.RecensioneRequestDTO;
import gestione_museo.project_work.dto.RecensioneResponseDTO;
import gestione_museo.project_work.models.Recensione;
import gestione_museo.project_work.repository.RecensioneRepository;
import gestione_museo.project_work.services.RecensioneService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recensioni")
public class RecensioneController {

    @Autowired
    private RecensioneService repo;

    //MOSTRARE TUTTE LE RECENSIONI
    @GetMapping()
    public List<Recensione> getRecensioni() {
        return repo.getTutteLeRecensioni();
    }

    //AGGIUNGERE NUOVA RECENSIONE
    @PostMapping("/nuovaRecensione")
    public ResponseEntity<RecensioneResponseDTO> creaRecensione (@Valid @RequestBody RecensioneRequestDTO dto) {
        return ResponseEntity.ok(repo.salvaRecensione(dto));
    }

    //MODIFICARE RECENSIONE
    @PutMapping("/{Id}")
    public ResponseEntity<RecensioneResponseDTO> modificaRecensione (@PathVariable Long Id, @RequestBody RecensioneRequestDTO dto){
        return ResponseEntity.ok(repo.modificaRecensione(Id,dto));
    }

    //ELIMINARE RECENSIONE
    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> eliminaRecensione (@PathVariable Long Id) {
        repo.eliminaRecensione(Id);
        return ResponseEntity.ok().build();
    }

}
