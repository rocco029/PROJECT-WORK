package gestione_museo.project_work.security;

import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

    @Service
    public class CustomUserDetailsService implements UserDetailsService {

        @Autowired
        private UtenteRepository utenteRepository;



        @Override
        public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
            System.out.println("DEBUG: Cerco nel DB l'email: [" + email + "]");
            var utente = utenteRepository.findByEmail(email)
                    .orElseThrow(() -> { System.out.println("DEBUG: L'email [" + email + "] non esiste nel DB!");
                        return new UsernameNotFoundException("Utente non trovato");
                    });

            return User.builder()
                    .username(utente.getEmail())
                    .password(utente.getPassword())
                    .authorities(new SimpleGrantedAuthority(utente.getRuolo()))
                    .build();


        }



    }
