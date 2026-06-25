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

    //mostrare tutte le recensioni
    @GetMapping()
    public List<Recensione> getRecensioni() {
        return repo.getTutteLeRecensioni();
    }

    @PostMapping("/nuovaRecensione")
    public ResponseEntity<RecensioneResponseDTO> creaRecensione (@Valid @RequestBody RecensioneRequestDTO dto) {
        return ResponseEntity.ok(repo.salvaRecensione(dto));
    }

    @PutMapping("/{Id}")
    public ResponseEntity<RecensioneResponseDTO> modificaRecensione (@PathVariable Long Id, @RequestBody RecensioneRequestDTO dto){
        return ResponseEntity.ok(repo.modificaRecensione(Id,dto));
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<String> eliminaRecensione (@PathVariable Long Id) {
        repo.eliminaRecensione(Id);
        return ResponseEntity.ok("Recensione eliminata");
    }

}
