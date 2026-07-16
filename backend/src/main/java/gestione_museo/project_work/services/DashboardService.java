package gestione_museo.project_work.services;

import gestione_museo.project_work.dto.DashboardDTO;
import gestione_museo.project_work.dto.EventoPrenotazioniDTO;
import gestione_museo.project_work.dto.EventoUltimaPrenotazioneDTO;
import gestione_museo.project_work.dto.UltimaPrenotazioneDTO;
import gestione_museo.project_work.models.Evento;
import gestione_museo.project_work.models.Prenotazione;
import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.repository.EventoRepository;
import gestione_museo.project_work.repository.PrenotazioneRepository;
import gestione_museo.project_work.repository.UtenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class DashboardService {

    @Autowired
    private UtenteRepository urepo;

    @Autowired
    private EventoRepository erepo;

    @Autowired
    private PrenotazioneRepository prepo;

    private String eventoPiuPrenotato;
    private Long maxPrenotazioni;


    public DashboardDTO getDashboard(){
        DashboardDTO dto = new DashboardDTO();

        dto.setTotaleUtenti(urepo.count());
        dto.setTotaleEventi(erepo.count());
        dto.setTotalePrenotazioni(prepo.count());

        List<Object[]> result = prepo.findEventiOrdinatiPerPrenotazioni();

        List<String> topEventi = new ArrayList<>();
        Long max = 0L;

        if (!result.isEmpty()) {
             max = ((Number) result.get(0)[1]).longValue();

            for (Object[] row : result) {

                String titolo = String.valueOf(row[0]);
                Long count = ((Number) row[1]).longValue();

                if (count.equals(max)) {
                    topEventi.add((titolo));
                } else {
                    break;
                }
            }
        }

        dto.setEventiPiuPrenotati(topEventi);
        dto.setMaxPrenotazioni(max);

        dto.setPrenotazioniEvento(getPrenotazioniPerEvento());
        dto.setUltimePrenotazioni(getUltimePrenotazioni());

        return dto;

    }


    public List<EventoPrenotazioniDTO> getPrenotazioniPerEvento() {

        List<Object[]> result = prepo.findPrenotazioniPerEvento();

        return result.stream()
                .map(row -> new EventoPrenotazioniDTO(
                        (String) row[0],
                        ((Number) row[1]).longValue()
                ))
                .toList();
    }

    public List<UltimaPrenotazioneDTO> getUltimePrenotazioni() {

        return prepo.findUltimePrenotazioni(PageRequest.of(0, 5))
                .stream()
                .map(p -> new UltimaPrenotazioneDTO(
                        p.getUtente().getNome() + " " + p.getUtente().getCognome(),
                        p.getEvento().getTitolo(),
                        p.getDataPrenotazione()
                ))
                .toList();
    }

    public List<EventoUltimaPrenotazioneDTO> getEventiConUltimaPrenotazione() {

        return prepo.findEventiConUltimaPrenotazione()
                .stream()
                .map(r -> new EventoUltimaPrenotazioneDTO(
                        ((Evento) r[0]).getTitolo(),
                        ((Utente) r[1]).getNome() + " " + ((Utente) r[1]).getCognome(),
                        (LocalDateTime) r[2]
                ))
                .toList();
    }


}
