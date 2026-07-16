package gestione_museo.project_work.dto;

import jakarta.validation.constraints.*;

public class RecensioneRequestDTO {


    @NotNull(message = "Il voto è obbligatorio")
    @Min(value = 1, message = "Voto minimo 1")
    @Max(value = 5, message = "Voto massimo 5")
    private Integer voto;

    @NotBlank(message = "Inserisci un commento")
    @Size(max = 500, message = "Lunghezza massima superata")
    private String commento;

    public Integer getVoto() {
        return voto;
    }

    public void setVoto(Integer voto) {
        this.voto = voto;
    }

    public String getCommento() {
        return commento;
    }

    public void setCommento(String commento) {
        this.commento = commento;
    }
}
