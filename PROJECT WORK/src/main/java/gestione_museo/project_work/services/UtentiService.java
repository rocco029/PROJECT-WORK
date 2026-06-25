package gestione_museo.project_work.services;

import gestione_museo.project_work.dto.UtenteRequestDTO;
import gestione_museo.project_work.dto.UtenteResponseDTO;
import gestione_museo.project_work.exception.BadRequestException;
import gestione_museo.project_work.exception.ConflictException;
import gestione_museo.project_work.exception.NotFoundException;
import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;

@Service
public class UtentiService {

    @Autowired
    private UtenteRepository repo;

    //metodo per ottenre tutti gli utenti
    public List<UtenteResponseDTO> getAll(){
        return repo.findAll().stream().map(this::toDTO).toList();
    }


    //per salvare un utente
    public UtenteResponseDTO save(UtenteRequestDTO dto){

        if(repo.findByEmail(dto.getEmail()).isPresent()){
            throw new ConflictException("Email già registrata");
        }

        Utente u = new Utente();
                u.setNome(dto.getNome());
                u.setCognome(dto.getCognome());
                u.setEmail(dto.getEmail());
                u.setPassword(dto.getPassword());
                u.setRuolo("Utente");

        return toDTO(repo.save(u));
    }

    // per eliminare un utente
    public void delete(Long id){
        if ( repo.findById(id).isPresent()){
            repo.deleteById(id);
        }
    }

    //per modificare un utente
    public UtenteResponseDTO modica (Long id, UtenteRequestDTO dto){

        Utente u = repo.findById(id).orElseThrow(() -> new NotFoundException("Utente non trovato"));

        Optional<Utente> userWithEmail = repo.findByEmail(dto.getEmail());

        if (userWithEmail.isPresent() &&
                !userWithEmail.get().getId().equals(id)) {

            throw new ConflictException("Email già registrata");
        }

        u.setNome(dto.getNome());
        u.setCognome(dto.getCognome());
        u.setEmail(dto.getEmail());
        u.setRuolo(dto.getRuolo());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            u.setPassword(dto.getPassword());
        }

        return toDTO(repo.save(u));


    }

    //per trovare un utente con il suo ID
    public UtenteResponseDTO findById(Long id) {

        Utente u = repo.findById(id).orElseThrow(() -> new NotFoundException("Utente non trovato"));
        return toDTO(u);
    }

    // per trovare un utente tramite email
    public UtenteResponseDTO getByEmail(String email) {
        Utente u = repo.findByEmail(email).orElseThrow(() -> new NotFoundException("Email non trovata"));
        return toDTO(u);
    }

    private UtenteResponseDTO toDTO(Utente u){
        return new UtenteResponseDTO(
                u.getId(),
                u.getNome(),
                u.getCognome(),
                u.getEmail(),
                u.getRuolo()
        );

    }

}
