package gestione_museo.project_work.controllers;

import gestione_museo.project_work.dto.PrenotazioneRequestDTO;
import gestione_museo.project_work.dto.PrenotazioneResponseDTO;
import gestione_museo.project_work.dto.PrenotazioneUpdateDTO;
import gestione_museo.project_work.models.Prenotazione;
import gestione_museo.project_work.services.PrenotazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prenotazioni")
public class PrenotazioneController {



    @Autowired
    private PrenotazioneService service;

    @GetMapping()
    public List<PrenotazioneResponseDTO> findAll(){
        return service.findAll();
    }

    @GetMapping("/admin")
    public List<PrenotazioneResponseDTO> getAllAdmin() {
        return service.getAllAdmin();
    }

    @PostMapping()
    public PrenotazioneResponseDTO save(@RequestBody PrenotazioneRequestDTO dto){
        return service.save(dto);
    }

    @PreAuthorize("hasRole('ADMIN)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

    @PutMapping("/{id}")
    public PrenotazioneResponseDTO update(@RequestBody PrenotazioneUpdateDTO dto, @PathVariable Long id){
        return service.modifica(id,dto);
    }

    @GetMapping("/{id}")
    public PrenotazioneResponseDTO findById(@PathVariable Long id){
        return service.findById(id);
    }





}
