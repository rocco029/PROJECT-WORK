package gestione_museo.project_work.controllers;


import gestione_museo.project_work.dto.DashboardDTO;
import gestione_museo.project_work.dto.EventoPrenotazioniDTO;
import gestione_museo.project_work.dto.UltimaPrenotazioneDTO;
import gestione_museo.project_work.services.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.processing.Generated;
import java.util.List;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping()
    public DashboardDTO dashboard(){
        return service.getDashboard();
    }


    @GetMapping("/prenotazioniEvento")
    public List<EventoPrenotazioniDTO> getPrenotazioniPerEvento(){
        return service.getPrenotazioniPerEvento();
    }

    @GetMapping("/ultimePrenotazioni")
    public List<UltimaPrenotazioneDTO>   getUltimePrenotazioni(){
        return service.getUltimePrenotazioni();
    }


}
