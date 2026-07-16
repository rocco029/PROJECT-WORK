import {ChangeDetectionStrategy, ChangeDetectorRef, Component, inject, OnInit} from '@angular/core';
import {Auth} from '../services/authService/auth';
import {DatePipe} from '@angular/common';
import {CommonModule} from '@angular/common';
import {BehaviorSubject, Subscription} from 'rxjs';
import {FormsModule} from '@angular/forms';
import {PrenotazioniService} from '../services/prenotazioniService/prenotazioni-service';
import {EventiService} from '../services/eventiService/eventi-service';
import {UtentiService} from '../services/utentiService/utenti-service';
import {RecensioniService} from '../services/recensioniService/recensioni-service';

@Component({
  selector: 'app-admin',
  imports: [DatePipe,CommonModule,FormsModule],
  templateUrl: './admin.html',
  styleUrl: './admin.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class Admin implements OnInit {
  prenotazioni: Prenotazione[] = [];

  prenotazione: any = {};

  prenotazioneInModifica: any = null;

  prenotazioni$ = new BehaviorSubject<Prenotazione[]>([]);

  public utenti: Utente[] = [];
  eventi: Evento[] = [];

  vista: 'tutti' | 'utenti' | 'eventi' | 'prenotazioni' | 'recensioni' = 'tutti';

  filtriSelezionati: string[] = [];

  errorMessaggio: string | null = null;

  public utenteInModifica: Utente | null = null;

  public eventiInModifica: any = null;

  private subscription: Subscription = new Subscription();

  private cdr = inject(ChangeDetectorRef);
  private auth = inject(Auth);

  isEdit = false;

  showFormPrenotazione = false;

  loading: boolean = false;

  nuovoUtente: UtenteRequest = {
    nome: '',
    cognome: '',
    email: '',
    password: '',
    ruolo: null
  };

  nuovoEvento = {
    titolo: '',
    dataEvento: '',
    luogoEvento: '',
    postiDisponibili: 0,
    categoria: '',
    descrizione: ''
  };

  nuovaPrenotazione: PrenotazioneCreateDTO = {
    utenteId: null,
    eventoId: null,
  };

  showFormUtente = false;
  showFormEvento = false;


  constructor(
    private pre: PrenotazioniService,
    private eve: EventiService,
    public ute: UtentiService,
    public rec: RecensioniService
  ) {}

  ngOnInit(): void {
    this.caricaUtenti();
    this.caricaEventi();
    this.caricaPrenotazioni();
    this.caricaRecensioni();

  }

  caricaPrenotazioni(): void {
    this.pre.getAllPrenotazioniAdmin().subscribe(data => {
      this.prenotazioni$.next(
        data.map(p => ({
          ...p,
          dataPrenotazione: new Date(p.dataPrenotazione)
        }))
      );
    });
  }

  ngOnDestroy(): void {
    this.subscription.unsubscribe();
  }

  elimina(id:number): void{
    if (confirm('Sei sicuro di voler eliminare questa prenotazione?')) {
      this.pre.deletePrenotazione(id).subscribe({
        next: () => {
          this.prenotazioni = this.prenotazioni.filter(p => p.Id !== id);
          this.cdr.markForCheck();
        },
        error: (err) => alert("Errore durante l'eliminazione: " + err.message)
      });
      this.cdr.markForCheck();

    }
  }

  caricaUtenti(): void{

    this.loading = true;

    this.ute.getAllUtenti().subscribe({
      next: (data: Utente[]) => {
        this.utenti = data;
        this.loading = false;
        this.cdr.markForCheck();

      },
      error: (err) => {
        console.error("Errore nel caricamento utenti: ",err);
        this.loading = false;
        this.cdr.markForCheck();

      }
    })
  }

  apriModifica(u: Utente){
    this.utenteInModifica = JSON.parse(JSON.stringify(u));
  }

  salvaModifica() {
    if (!this.utenteInModifica) return;

    const payload = {
      id: this.utenteInModifica.id,
      nome: this.utenteInModifica.nome,
      cognome: this.utenteInModifica.cognome,
      email: this.utenteInModifica.email,
      ruolo: this.utenteInModifica.ruolo
    };

    this.ute.modificaUtente(this.utenteInModifica.id, payload)
      .subscribe({
        next: () => {
          this.utenteInModifica = null;
          this.caricaUtenti();
          this.cdr.markForCheck();
          this.cdr.markForCheck();
        },
        error: (err) => {
          console.error("ERRORE COMPLETO:", err);

          alert(
            "Status: " + err.status +
            "\nMessaggio: " + JSON.stringify(err.error)
          );
        }
      });
  }

  eliminaUtente(id: number): void {
    if (confirm('Sei sicuro di voler eliminare questo utente? Questa operazione è irreversibile.')) {
      this.ute.deleteUtente(id).subscribe({
        next: () => {
          console.log("Utente eliminato con successo");
          this.caricaUtenti();


        },
        error: (err) => {
          console.error("Errore durante l'eliminazione:", err);
          alert("Impossibile eliminare l'utente.");
        }
      });
    }
  }

  aggiungiUtente(): void {
    this.ute.aggiungiUtente(this.nuovoUtente).subscribe({
      next: () => {
        alert("Utente creato con successo");
        this.caricaUtenti();
        this.chiudiFormUtente();
        this.cdr.markForCheck();
      },
      error: (err) => {
        alert(err.status === 409 ? "Email già esistente" : "Errore creazione utente");
      }
    });
  }

  apriFormUtente(): void {
    this.showFormUtente = true;
  }

  chiudiFormUtente(): void {
    this.showFormUtente = false;

    this.nuovoUtente = {
      nome: '',
      cognome: '',
      email: '',
      password: '',
      ruolo: null
    };
  }

  caricaEventi(): void {
    this.eve.getEventi().subscribe({
      next: (data) => {
        this.eventi = data;
        this.cdr.markForCheck();
      },
      error: (err) => {
        console.error("Errore eventi", err);
      }
    });
  }

  aggiungiEvento(): void {
    this.eve.aggiungiEvento(this.nuovoEvento).subscribe({
      next: () => {
        this.caricaEventi();
        this.chiudiFormEvento();
      },
      error: (err) => console.error(err)
    });
  }

  eliminaEvento(id: number): void {
    if (confirm("Eliminare evento?")) {
      this.eve.eliminaEvento(id).subscribe({
        next: () => this.caricaEventi(),
        error: (err) => console.error(err)
      });
    }
  }

  apriFormEvento() {
    this.showFormEvento = true;
  }

  chiudiFormEvento() {
    this.showFormEvento = false;

    this.nuovoEvento = {
      titolo: '',
      dataEvento: '',
      luogoEvento: '',
      postiDisponibili: 0,
      categoria: '',
      descrizione: ''
    };
  }

  apriModificaEvento(e: any) {
    this.eventiInModifica = { ...e };
  }

  salvaEvento() {
    this.eve.modificaEvento(this.eventiInModifica.id, this.eventiInModifica)
      .subscribe({
        next: () => {
          this.eventiInModifica = null;
          this.caricaEventi();
          this.cdr.markForCheck();

        },
        error: (err) => console.error(err)
      });
  }

  isActive(tipo: string): boolean {
    return this.filtriSelezionati.includes(tipo);
  }

  toggleFiltro(tipo: string): void {
    if (this.filtriSelezionati.includes(tipo)) {
      this.filtriSelezionati = this.filtriSelezionati.filter(t => t !== tipo);
    } else {
      this.filtriSelezionati.push(tipo);
    }
  }

  menuFiltriAperto = false;

  toggleMenu(): void {
    this.menuFiltriAperto = !this.menuFiltriAperto;
  }

  apriNuovaPrenotazione() {
    this.isEdit = false;
    this.prenotazione = {} as Prenotazione;
    this.showFormPrenotazione = true;
  }

  apriModificaPrenotazione(p: any) {
    this.prenotazioneInModifica = {
      Id: p.Id,
      eventoId: p.eventoId,
      nomeCompleto: `${p.nomeCliente} ${p.cognomeCliente}`,
      emailCliente: p.emailCliente
    };
  }

  salvaPrenotazione() {

    const id = this.prenotazioneInModifica.Id;

    if (!id) {
      return;
    }

    const parti = this.prenotazioneInModifica.nomeCompleto.split(' ');

    const dto = {
      eventoId: this.prenotazioneInModifica.eventoId,
      nomeCliente: parti[0],
      cognomeCliente: parti.slice(1).join(' '),
      emailCliente: this.prenotazioneInModifica.emailCliente
    };

    this.pre.modificaPrenotazione(id, dto)
      .subscribe({
        next: (res) => {

          this.caricaPrenotazioni();

          this.prenotazioneInModifica = null;
          this.cdr.markForCheck();

        },
        error: (err) => {
            console.error(err);
          }
      });
  }

  eliminaPrenotazione(id: number): void {
    if (!confirm('Sei sicuro di voler eliminare questa prenotazione?')) {
      return;
    }

    this.pre.deletePrenotazione(id).subscribe({
      next: () => {
        this.caricaPrenotazioni();
      },
      error: (err) => {
        console.error('Errore eliminazione prenotazione:', err);
        alert('Errore durante l\'eliminazione');
      }
    });
  }

  apriFormPrenotazione(): void {

    this.nuovaPrenotazione = {
      utenteId: null,
      eventoId: null
    };

    this.showFormPrenotazione = true;

  }

  creaPrenotazione() {

    this.pre.creaPrenotazione(this.nuovaPrenotazione)
      .subscribe({
        next: (res) => {
          this.caricaPrenotazioni();
          this.showFormPrenotazione = false;

          this.nuovaPrenotazione = {
            utenteId: null,
            eventoId: null
          };
        },

        error: (err) => {
          console.error("ERRORE CREAZIONE:", err);
          alert(err.error?.message || "Errore creazione prenotazione");
        }
      });
  }

  chiudiFormPrenotazione(): void {

    this.showFormPrenotazione = false;
    this.prenotazioneInModifica = null;

    this.nuovaPrenotazione = {
      utenteId: null,
      eventoId: null
    };

  }


  recensioni$ = new BehaviorSubject<any[]>([]);

  caricaRecensioni(): void {
    this.rec.getTutteLeRecensioni().subscribe({
      next: (data) => {
        this.recensioni$.next(data);
      },
      error: (err) => {
        console.error("Errore caricamento recensioni", err);
      }
    });
  }

  eliminaRecensione(id: number): void {

    if (confirm("Sei sicuro di voler eliminare questa recensione?")) {

      this.rec.eliminaRecensione(id).subscribe({
        next: () => {
          this.caricaRecensioni();
          this.cdr.markForCheck();
        },
        error: (err) => {
          console.error("Errore eliminazione recensione", err);
        }
      });

    }
  }

  recensioneInModifica: any = null;

  apriModificaRecensione(recensione: any): void {

    this.recensioneInModifica = {
      id: recensione.id,
      voto: recensione.voto,
      commento: recensione.commento
    };

  }

  salvaModificaRecensione(): void {

    const id = this.recensioneInModifica.id;

    const dto = {
      voto: this.recensioneInModifica.voto,
      commento: this.recensioneInModifica.commento
    };


    this.rec.modificaRecensione(id, dto)
      .subscribe({

        next: () => {

          this.recensioneInModifica = null;
          this.caricaRecensioni();
          this.cdr.markForCheck();

        },

        error: (err) => {
          console.error("Errore modifica recensione:", err);
        }

      });

  }

  annullaModificaRecensione(): void {
    this.recensioneInModifica = null;
  }

  showFormRecensione = false;

  nuovaRecensione = {
    voto: 5,
    commento: ''
  };

  apriFormRecensione(): void {
    this.showFormRecensione = true;

    this.nuovaRecensione = {
      voto: 5,
      commento: ''
    };
  }

  chiudiFormRecensione(): void {
    this.showFormRecensione = false;

    this.nuovaRecensione = {
      voto: 0,
      commento: ''
    };
  }

  creaRecensione(): void {

    this.rec.addRecensione(this.nuovaRecensione)
      .subscribe({

        next: () => {

          this.caricaRecensioni();

          this.chiudiFormRecensione();

          this.cdr.markForCheck();

        },

        error: (err) => {
          console.error("Errore creazione recensione", err);
        }

      });

  }


}

export interface Prenotazione {
  Id: number;
  dataPrenotazione: string | Date;
  nomeCliente: string;
  cognomeCliente: string;
  emailCliente: string;
  nomeEvento: string;
  dataEvento: string | Date;
}

export interface Evento {
  id: number;
  titolo: string;
  dataEvento: string;
  luogoEvento: string;
  postiDisponibili: number;
  categoria: string;
  descrizione: string;
}

export interface Utente {
  id: number;
  nome: string;
  cognome: string;
  email: string;
  ruolo: string;
}

export interface UtenteRequest {
  nome: string;
  cognome: string;
  email: string;
  password: string;
  ruolo: null
}

export interface PrenotazioneCreateDTO {
  utenteId: number | null;
  eventoId: number | null;
}

export interface PrenotazioneUpdateDTO {
  Id: number;
  eventoId: number;
}

export interface Recensione {
  id: number;
  voto: number;
  commento: string;
  nomeCompleto: string;
  dataCreazione: string;
}
