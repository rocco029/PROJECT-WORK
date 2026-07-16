package gestione_museo.project_work.controllers;

import gestione_museo.project_work.dto.LoginRequestDTO;
import gestione_museo.project_work.dto.UtenteRequestDTO;
import gestione_museo.project_work.dto.UtenteResponseDTO;
import gestione_museo.project_work.models.Utente;
import gestione_museo.project_work.repository.UtenteRepository;
import gestione_museo.project_work.security.JwUtil;
import gestione_museo.project_work.services.UtenteService;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwUtil jwUtil;

    @Autowired
    private UtenteService utenteService;

    @Autowired
    private UtenteRepository urepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO request){

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()
                )
        );

        Utente utente = urepo.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("Utente non trovato"));

        String token = jwUtil.generateToken(utente);

            return ResponseEntity.ok(Map.of(
                    "token", token
            ));

    }

    @PostMapping("/register")
    public UtenteResponseDTO registrazione(@RequestBody UtenteRequestDTO request){

        Utente u = new Utente();
        u.setNome(request.getNome());
        u.setCognome(request.getCognome());
        u.setEmail(request.getEmail());
        u.setPassword(request.getPassword());

        u.setRuolo("Utente");

        Utente saved = utenteService.save(u);

        return new UtenteResponseDTO(
                saved.getId(),
                saved.getNome(),
                saved.getCognome(),
                saved.getEmail(),
                saved.getRuolo()
        );
    }



}
