package gestione_museo.project_work.dto;

import java.time.LocalDateTime;

public class RecensioneResponseDTO {
    private Long id;
    private Integer voto;
    private String commento;
    private String nomeCompleto;
    private LocalDateTime dataCreazione;

    public RecensioneResponseDTO() {}

    public RecensioneResponseDTO(Long id, Integer voto, String commento, LocalDateTime dataCreazione, String nomeCompleto) {
        this.id = id;
        this.voto = voto;
        this.commento = commento;
        this.dataCreazione = dataCreazione;
        this.nomeCompleto = nomeCompleto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public String setNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }
}
