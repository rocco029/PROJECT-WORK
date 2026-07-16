package gestione_museo.project_work.dto;

import java.time.LocalDateTime;

public class UltimaPrenotazioneDTO {

    private String utente;
    private String evento;
    private LocalDateTime dataPrenotazione;

    public UltimaPrenotazioneDTO(String utente, String evento, LocalDateTime dataPrenotazione) {
        this.utente = utente;
        this.evento = evento;
        this.dataPrenotazione = dataPrenotazione;
    }

    public String getUtente() {
        return utente;
    }

    public void setUtente(String utente) {
        this.utente = utente;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public LocalDateTime getDataPrenotazione() {
        return dataPrenotazione;
    }

    public void setDataPrenotazione(LocalDateTime dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }
}
