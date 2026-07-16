package gestione_museo.project_work.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PrenotazioneResponseDTO {

    private Long Id;
    private LocalDateTime dataPrenotazione;
    private Long utenteId;
    private Long eventoId;
    private String nomeEvento;
    private String nomeCliente;
    private String cognomeCliente;
    private String emailCliente;
    private LocalDate dataEvento;

    public PrenotazioneResponseDTO() {}

    public PrenotazioneResponseDTO(Long id, LocalDateTime dataPrenotazione, Long utenteId, Long eventoId, String nomeEvento, String nomeCliente, String cognomeCliente, String emailCliente, LocalDate dataEvento) {
        Id = id;
        this.dataPrenotazione = dataPrenotazione;
        this.utenteId = utenteId;
        this.eventoId = eventoId;
        this.nomeEvento = nomeEvento;
        this.nomeCliente = nomeCliente;
        this.cognomeCliente = cognomeCliente;
        this.emailCliente = emailCliente;
        this.dataEvento = dataEvento;
    }


    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public LocalDateTime getDataPrenotazione() {
        return dataPrenotazione;
    }

    public void setDataPrenotazione(LocalDateTime dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }

    public Long getUtenteId() {
        return utenteId;
    }

    public void setUtenteId(Long utenteId) {
        this.utenteId = utenteId;
    }

    public Long getEventoId() {
        return eventoId;
    }

    public void setEventoId(Long eventoId) {
        this.eventoId = eventoId;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getCognomeCliente() {
        return cognomeCliente;
    }

    public void setCognomeCliente(String cognomeCliente) {
        this.cognomeCliente = cognomeCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
    }

    @Override
    public String toString() {
        return "PrenotazioneResponseDTO{" +
                "Id=" + Id +
                ", dataPrenotazione=" + dataPrenotazione +
                ", utenteId=" + utenteId +
                ", eventoId=" + eventoId +
                ", nomeEvento='" + nomeEvento + '\'' +
                ", nomeCliente='" + nomeCliente + '\'' +
                ", cognomeCliente='" + cognomeCliente + '\'' +
                ", emailCliente='" + emailCliente + '\'' +
                '}';
    }
}
