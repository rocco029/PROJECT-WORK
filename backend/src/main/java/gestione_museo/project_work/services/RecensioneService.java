package gestione_museo.project_work.services;

import gestione_museo.project_work.dto.RecensioneRequestDTO;
import gestione_museo.project_work.dto.RecensioneResponseDTO;
import gestione_museo.project_work.models.Recensione;
import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.repository.RecensioneRepository;
import gestione_museo.project_work.repository.UtenteRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecensioneService {

    @Autowired
    private RecensioneRepository repo;

    @Autowired
    private UtenteRepository utenteRepository;

    public List<Recensione> getTutteLeRecensioni(){

        return repo.findAll();

    }

    @Transactional
    public RecensioneResponseDTO salvaRecensione (RecensioneRequestDTO dto) {

        String emailAutenticata = SecurityContextHolder.getContext().getAuthentication().getName();
        Utente utente = utenteRepository.findByEmail(emailAutenticata).orElseThrow(() -> new RuntimeException("Utente non trovato"));

        Recensione rec = new Recensione();
        rec.setVoto(dto.getVoto());
        rec.setCommento(dto.getCommento());
        rec.setUtente(utente);

        Recensione salvata = repo.save(rec);

        return new RecensioneResponseDTO(
                salvata.getId(),
                salvata.getVoto(),
                salvata.getCommento(),
                salvata.getDataCreazione(),
                utente.getNome()+ " " + utente.getCognome()
        );
    }

    private RecensioneResponseDTO mapToResponse(Recensione recensione) {

        Utente u = recensione.getUtente();
        String nomeCompleto = u.getNome() + " " + u.getCognome();

        return new RecensioneResponseDTO(
                recensione.getId(),
                recensione.getVoto(),
                recensione.getCommento(),
                recensione.getDataCreazione(),
                nomeCompleto
        );
    }

    public RecensioneResponseDTO modificaRecensione ( Long Id, @Valid RecensioneRequestDTO dto) {

        Recensione recensioneEsistente = repo.findById(Id).orElseThrow(()-> new RuntimeException("Recensione non trovato con questo ID"));

        recensioneEsistente.setVoto(dto.getVoto());
        recensioneEsistente.setCommento(dto.getCommento());

        Recensione salvata = repo.save(recensioneEsistente);

        Utente u = salvata.getUtente();

        return new RecensioneResponseDTO(
                salvata.getId(),
                salvata.getVoto(),
                salvata.getCommento(),
                salvata.getDataCreazione(),
                u.getNome() + " " + u.getCognome()

        );
    }

    @Transactional
    public void eliminaRecensione (Long Id) {
        if(!repo.existsById(Id)) {
            throw new RuntimeException("Recensione non trovata");
        }

        repo.deleteById(Id);
    }

}
