package gestione_museo.project_work.services;

import gestione_museo.project_work.dto.PrenotazioneRequestDTO;
import gestione_museo.project_work.dto.PrenotazioneResponseDTO;
import gestione_museo.project_work.dto.PrenotazioneUpdateDTO;
import gestione_museo.project_work.exception.BadRequestException;
import gestione_museo.project_work.exception.ConflictException;
import gestione_museo.project_work.exception.ForbiddenException;
import gestione_museo.project_work.exception.NotFoundException;
import gestione_museo.project_work.models.Evento;
import gestione_museo.project_work.models.Prenotazione;
import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.repository.EventoRepository;
import gestione_museo.project_work.repository.PrenotazioneRepository;
import gestione_museo.project_work.repository.UtenteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PrenotazioneService {

    @Autowired
    private UtenteRepository urepo;

    @Autowired
    private EventoRepository erepo;

    @Autowired
    private PrenotazioneRepository prepo;

    private String getCurrentUserEmail() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getName();
    }

    private boolean isAdmin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    public List<PrenotazioneResponseDTO> findAll(){

        List<Prenotazione> lista;

        if(isAdmin()){
            lista = prepo.findAll();
        } else {
            String email = getCurrentUserEmail();

            System.out.println("DEBUG: Sto cercando nel DB l'utente con email: '" + email + "'");

            Utente u = urepo.findByEmail(email).orElseThrow(() -> new NotFoundException("Utente non trovato"));

            lista = prepo.findByUtenteId(u.getId());
        }
        return lista.stream()
                .map(this::map)
                .toList();
        }



    //aggiungere prenotazione
    @Transactional
    public PrenotazioneResponseDTO save(PrenotazioneRequestDTO dto) {

        Utente u;

        // se utenteId è presente → admin crea per altri
        if (dto.getUtenteId() != null) {
            u = urepo.findById(dto.getUtenteId())
                    .orElseThrow(() -> new NotFoundException("Utente non trovato"));
        }
        // altrimenti → utente loggato
        else {
            String email = getCurrentUserEmail();

            u = urepo.findByEmail(email)
                    .orElseThrow(() -> new NotFoundException("Utente non trovato"));
        }

        Evento e = erepo.findById(dto.getEventoId())
                .orElseThrow(() -> new NotFoundException("Evento non trovato"));

        boolean giaPrenotato = prepo.existsByUtenteIdAndEventoId(u.getId(), e.getId());

        if (giaPrenotato) {
            throw new ConflictException("Prenotazione già effettuata per questo evento");
        }

        if (e.getPostiDisponibili() <= 0) {
            throw new ConflictException("Evento al completo: nessun posto disponibile");
        }

        e.setPostiDisponibili(e.getPostiDisponibili() - 1);
        erepo.save(e);

        Prenotazione p = new Prenotazione();
        p.setUtente(u);
        p.setEvento(e);
        p.setDataPrenotazione(LocalDateTime.now());

        return map(prepo.save(p));
    }


    //eliminare prenotazione

    public void delete(Long id){

        Prenotazione p = prepo.findById(id).orElseThrow(() -> new NotFoundException("Prenotazione non trovata"));

        Evento e = p.getEvento();
        e.setPostiDisponibili(e.getPostiDisponibili() + 1);
        erepo.save(e);

        prepo.delete(p);

    }

    //modificare prenotazione ( solo data oppure cambiare id dell evento/utente della prenotazione)
    @Transactional
    public PrenotazioneResponseDTO modifica(Long id, PrenotazioneUpdateDTO dto) {

        Prenotazione p = prepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Prenotazione non trovata"));

        Evento vecchioEvento = p.getEvento();

        Evento nuovoEvento = erepo.findById(dto.getEventoId())
                .orElseThrow(() -> new NotFoundException("Evento non trovato"));

        // 🔥 gestione cambio evento
        if (!vecchioEvento.getId().equals(nuovoEvento.getId())) {

            vecchioEvento.setPostiDisponibili(vecchioEvento.getPostiDisponibili() + 1);
            erepo.save(vecchioEvento);

            if (nuovoEvento.getPostiDisponibili() <= 0) {
                throw new ConflictException("Evento al completo");
            }

            nuovoEvento.setPostiDisponibili(nuovoEvento.getPostiDisponibili() - 1);
            erepo.save(nuovoEvento);

            p.setEvento(nuovoEvento);
        }

        // 🔥 DATA SEMPRE COERENTE CON EVENTO
        p.setDataPrenotazione(LocalDateTime.now());

        // 🔥 aggiorno dati UTENTE (NON prenotazione)
        Utente u = p.getUtente();

        if (dto.getNomeCliente() != null) {
            u.setNome(dto.getNomeCliente());
        }

        if (dto.getCognomeCliente() != null) {
            u.setCognome(dto.getCognomeCliente());
        }

        if (dto.getEmailCliente() != null) {
            u.setEmail(dto.getEmailCliente());
        }

        urepo.save(u);

        Prenotazione updated = prepo.save(p);

        return map(updated);
    }

    //cercare prenotazione per id
    public PrenotazioneResponseDTO findById(Long id){


        Prenotazione p = prepo.findById(id).orElseThrow(() -> new NotFoundException("Prenotazione non trovata"));

        if (isAdmin()) {
            return map(p);
        }

        String email = getCurrentUserEmail();

        Utente u = urepo.findByEmail(email).orElseThrow(() -> new NotFoundException("Utente non trovato"));

        if (!p.getUtente().getId().equals(u.getId())) {
            throw new ForbiddenException("Non puoi vedere questa prenotazione");
        }


        return map(p);
    }


    private PrenotazioneResponseDTO map(Prenotazione p) {
        return new PrenotazioneResponseDTO(
                p.getId(),
                p.getDataPrenotazione(),
                p.getUtente().getId(),
                p.getEvento().getId(),
                p.getEvento().getTitolo(),
                p.getUtente().getNome(),
                p.getUtente().getCognome(),
                p.getUtente().getEmail()
        );
    }


    public List<PrenotazioneResponseDTO> getAllAdmin() {
        return prepo.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

}


