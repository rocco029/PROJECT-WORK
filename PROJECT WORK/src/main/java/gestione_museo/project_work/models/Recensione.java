package gestione_museo.project_work.models;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Recensione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer voto;
    private String commento;

    private LocalDateTime dataCreazione = LocalDateTime.now();

    @ManyToOne
    private Utente utente;


    public Recensione() {}


    public Recensione(Long id, Integer voto, String commento, Utente utente) {
        this.id = id;
        this.voto = voto;
        this.commento = commento;
        this.utente = utente;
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

    public Utente getUtente() {
        return utente;
    }

    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }
}
