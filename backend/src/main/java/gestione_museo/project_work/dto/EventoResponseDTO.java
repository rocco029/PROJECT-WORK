package gestione_museo.project_work.dto;

import java.time.LocalDate;

public class EventoResponseDTO {

    private Long id;
    private String titolo;
    private String descrizione;
    private LocalDate dataEvento;
    private String luogoEvento;
    private int postiDisponibili;
    private String categoria;

    public EventoResponseDTO() {}

    public EventoResponseDTO(Long id, String titolo, String descrizione, LocalDate dataEvento, String luogoEvento, int postiDisponibili, String categoria) {
        this.id = id;
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.dataEvento = dataEvento;
        this.luogoEvento = luogoEvento;
        this.postiDisponibili = postiDisponibili;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
        return "EventoResponseDTO{" +
                "id=" + id +
                ", titolo='" + titolo + '\'' +
                ", descrizione='" + descrizione + '\'' +
                ", dataEvento=" + dataEvento +
                ", luogoEvento='" + luogoEvento + '\'' +
                ", postiDisponibili=" + postiDisponibili +
                ", categoria='" + categoria + '\'' +
                '}';
    }
}
