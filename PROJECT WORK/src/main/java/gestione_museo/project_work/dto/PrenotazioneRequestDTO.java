package gestione_museo.project_work.dto;

import jakarta.persistence.Id;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class PrenotazioneRequestDTO {

    @NotNull(message = "Inserisci l'utente")
    private Long utenteId;

    @NotNull(message = "Inserisci l'evento")
    private Long eventoId;

    @NotNull(message = "Inserisci una data per la prenotazione")
    @FutureOrPresent (message = "Inserisci una data futura")
    private LocalDate dataPrenotazione;

    public PrenotazioneRequestDTO() {}

    public PrenotazioneRequestDTO(Long utenteID, Long eventoID, LocalDate dataPrenotazione) {
        this.eventoId = eventoID;
        this.dataPrenotazione = dataPrenotazione;
    }


    public Long getEventoId() {
        return eventoId;
    }

    public void setEventoId(Long eventoID) {
        this.eventoId = eventoID;
    }

    public LocalDate getDataPrenotazione() {
        return dataPrenotazione;
    }

    public void setDataPrenotazione(LocalDate dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }

    public Long getUtenteId() {
        return utenteId;
    }

    public void setUtenteId(Long utenteId) {
        this.utenteId = utenteId;
    }

    @Override
    public String toString() {
        return "PrenotazioneRequestDTO{" +
                ", eventoId=" + eventoId +
                ", dataPrenotazione=" + dataPrenotazione +
                '}';
    }
}
