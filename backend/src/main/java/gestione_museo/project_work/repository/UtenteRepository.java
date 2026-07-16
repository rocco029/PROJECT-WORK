package gestione_museo.project_work.repository;

import gestione_museo.project_work.models.Utente;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtenteRepository extends JpaRepository <Utente, Long> {

    Optional<Utente> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long Id);
}
