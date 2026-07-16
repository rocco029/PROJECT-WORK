package gestione_museo.project_work.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class LoginRequestDTO {

    @NotBlank(message = "Inserisci email")
    @Email(message = "Email non valida")
    private String email;

    @NotBlank(message = "Inserisci la password")
    @Size(min = 8, message = "La password deve avere almeno 8 caratteri")
    private String password;

    public LoginRequestDTO(){}

    public LoginRequestDTO(String email, String password) {
        this.email = email;
        this.password = password;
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
}
