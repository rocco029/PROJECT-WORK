package gestione_museo.project_work.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "prenotazione")
public class Prenotazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prenotazione")
    private Long id;

    @NotNull(message = "Inserisci una data")
    @FutureOrPresent
    @Column(name = "data_prenotazione")
    private LocalDateTime dataPrenotazione;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "id_utente")
    private Utente utente;


    @ManyToOne
    @JoinColumn( name ="id_evento")
    private Evento evento;



}
