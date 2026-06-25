package gestione_museo.project_work.services;

import gestione_museo.project_work.dto.UtenteRequestDTO;
import gestione_museo.project_work.dto.UtenteResponseDTO;
import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UtenteService {

    @Autowired
    private UtenteRepository utenteRepository;

    public Utente save(Utente u) {
        return utenteRepository.save(u);
    }


    public List<UtenteResponseDTO> getAllUtenti() {
        return utenteRepository.findAll().stream()
                .map(u -> new UtenteResponseDTO(
                        u.getId(),
                        u.getNome(),
                        u.getCognome(),
                        u.getEmail(),
                        u.getRuolo()
                ))
                .collect(Collectors.toList());
    }

    public UtenteResponseDTO modica(Long Id, UtenteRequestDTO dto) {
        // 1. Recupera l'utente esistente
        Utente utenteEsistente = utenteRepository.findById(Id)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        // 2. Controllo conflitti email (solo se l'email sta cambiando)
        if (utenteRepository.existsByEmailAndIdNot(dto.getEmail(), Id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email già registrata da un altro utente"
            );
        }

        utenteEsistente.setEmail(dto.getEmail());
        utenteEsistente.setRuolo(dto.getRuolo());

        Utente utenteSalvato = utenteRepository.save(utenteEsistente);

        return convertiInDTO(utenteSalvato);
    }

    private UtenteResponseDTO convertiInDTO(Utente utente) {
        return new UtenteResponseDTO(
                utente.getId(),
                utente.getNome(),
                utente.getCognome(),
                utente.getEmail(),
                utente.getRuolo()
        );
    }

}
