package gestione_museo.project_work.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UtenteRequestDTO {

    @NotBlank(message = "Inserisci il nome")
    @Size(min = 3, max = 50, message = "Inserisci almeno 3 caratteri")
    private String nome;

    @NotBlank(message = "Inserisci il cognome")
    @Size(min = 3,max = 50, message = "Inserisci almeno 3 caratteri")
    private String cognome;

    @NotBlank(message = "Inserisci la email")
    @Email(message = "Email non valida")
    private String email;

    @NotBlank(message = "Inserisci la password")
    @Size(min = 8, message = "La password deve avere almeno 8 caratteri")
    private String password;

    private String ruolo;


    public UtenteRequestDTO(){}

    public UtenteRequestDTO(String nome, String cognome, String email, String password, String ruolo) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.password = password;
        this.ruolo = ruolo;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public String getRuolo() {
        return ruolo;
    }

    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    @Override
    public String toString() {
        return "UtenteRequestDTO{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
