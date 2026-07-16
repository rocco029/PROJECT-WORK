package gestione_museo.project_work.dto;

import java.util.List;

public class DashboardDTO {

    private Long totaleUtenti;
    private Long totaleEventi;
    private Long totalePrenotazioni;

    private List<String> eventiPiuPrenotati;
    private Long maxPrenotazioni;


    private List<EventoPrenotazioniDTO> prenotazioniEvento;
    private List<UltimaPrenotazioneDTO> ultimePrenotazioni;


    public Long getTotaleUtenti() {
        return totaleUtenti;
    }

    public void setTotaleUtenti(Long totaleUtenti) {
        this.totaleUtenti = totaleUtenti;
    }

    public Long getTotaleEventi() {
        return totaleEventi;
    }

    public void setTotaleEventi(Long totaleEventi) {
        this.totaleEventi = totaleEventi;
    }

    public Long getTotalePrenotazioni() {
        return totalePrenotazioni;
    }

    public void setTotalePrenotazioni(Long totalePrenotazioni) {
        this.totalePrenotazioni = totalePrenotazioni;
    }


    public List<String> getEventiPiuPrenotati() {
        return eventiPiuPrenotati;
    }

    public void setEventiPiuPrenotati(List<String> eventiPiuPrenotati) {
        this.eventiPiuPrenotati = eventiPiuPrenotati;
    }

    public Long getMaxPrenotazioni() {
        return maxPrenotazioni;
    }

    public void setMaxPrenotazioni(Long maxPrenotazioni) {
        this.maxPrenotazioni = maxPrenotazioni;
    }

    public List<EventoPrenotazioniDTO> getPrenotazioniEvento() {
        return prenotazioniEvento;
    }

    public void setPrenotazioniEvento(List<EventoPrenotazioniDTO> prenotazioniEvento) {
        this.prenotazioniEvento = prenotazioniEvento;
    }

    public List<UltimaPrenotazioneDTO> getUltimePrenotazioni() {
        return ultimePrenotazioni;
    }

    public void setUltimePrenotazioni(List<UltimaPrenotazioneDTO> ultimePrenotazioni) {
        this.ultimePrenotazioni = ultimePrenotazioni;
    }
}
