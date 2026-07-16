package gestione_museo.project_work.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class EventoRequestDTO {


    @NotBlank(message = "Inserisci il nome dell'evento")
    @Size(min = 3, max = 50, message = "Il nome deve avere almeno 3 caratteri e massimo 50")
    private String titolo;

    @NotBlank (message = "Inserisci una descrizione per l'evento")
    @Size(min = 3, max = 200, message = "La descrizione deve avere almeno 3 caratteri e massimo 200")
    private String descrizione;

    @NotNull(message = "Inserisci la data dell'evento")
    @FutureOrPresent
    private LocalDate dataEvento;

    @NotBlank (message = "Inserisci il luogo dell'evento")
    @Size(min = 3, max = 50, message = "Il luogo deve avere almeno 3 caratteri e massimo 50")
    private String luogoEvento;

    @NotNull(message = "Inserisci i posti disponibili")
    @Min(value = 0, message = "I posti non possono essere negativi")
    private Integer postiDisponibili;

    @NotBlank (message = "Inserisci la categoria")
    @Size(min = 3, max = 50, message = "La categoria deve avere almeno 3 caratteri e massimo 50")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "La categoria può contenere solo lettere")
    private String categoria;

    public EventoRequestDTO() {}


    public EventoRequestDTO(String titolo, String descrizione, LocalDate dataEvento, String luogoEvento, int postiDisponibili, String categoria) {
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.dataEvento = dataEvento;
        this.luogoEvento = luogoEvento;
        this.postiDisponibili = postiDisponibili;
        this.categoria = categoria;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
    }

    public String getLuogoEvento() {
        return luogoEvento;
    }

    public void setLuogoEvento(String luogoEvento) {
        this.luogoEvento = luogoEvento;
    }

    public int getPostiDisponibili() {
        return postiDisponibili;
    }

    public void setPostiDisponibili(int postiDisponibili) {
        this.postiDisponibili = postiDisponibili;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "EventoRequestDTO{" +
                "titolo='" + titolo + '\'' +
                ", descrizione='" + descrizione + '\'' +
                ", dataEvento=" + dataEvento +
                ", luogoEvento='" + luogoEvento + '\'' +
                ", postiDisponibili=" + postiDisponibili +
                ", categoria='" + categoria + '\'' +
                '}';
    }


}
