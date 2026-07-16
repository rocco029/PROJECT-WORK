package gestione_museo.project_work.dto;

import java.time.LocalDateTime;

public class EventoUltimaPrenotazioneDTO {

    private String evento;
    private String ultimoUtente;
    private LocalDateTime dataPrenotazione;

    public EventoUltimaPrenotazioneDTO(String evento, String ultimoUtente, LocalDateTime dataPrenotazione) {
        this.evento = evento;
        this.ultimoUtente = ultimoUtente;
        this.dataPrenotazione = dataPrenotazione;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public String getUltimoUtente() {
        return ultimoUtente;
    }

    public void setUltimoUtente(String ultimoUtente) {
        this.ultimoUtente = ultimoUtente;
    }

    public LocalDateTime getDataPrenotazione() {
        return dataPrenotazione;
    }

    public void setDataPrenotazione(LocalDateTime dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }
}
