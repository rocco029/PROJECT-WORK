package gestione_museo.project_work.dto;

public class EventoPrenotazioniDTO {

    public String evento;
    public Long prenotazioni;


    public EventoPrenotazioniDTO(String evento, Long prenotazioni) {
        this.evento = evento;
        this.prenotazioni = prenotazioni;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public Long getPrenotazioni() {
        return prenotazioni;
    }

    public void setPrenotazioni(Long prenotazioni) {
        this.prenotazioni = prenotazioni;
    }
}
