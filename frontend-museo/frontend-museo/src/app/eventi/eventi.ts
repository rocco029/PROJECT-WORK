import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Auth } from '../services/authService/auth';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Router, RouterLink, NavigationEnd } from '@angular/router';
import {EventiService} from '../services/eventiService/eventi-service';

@Component({
  selector: 'app-eventi',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './eventi.html',
  styleUrl: './eventi.css',
})
export class Eventi implements OnInit {

  listaEventi: any[] = [];
  allEventi: any[] = [];

  searchTerm: string = "";
  selectedCategory: string = "";
  prossimiEventi: boolean = false;

  messaggiPrenotazione: { [key: number]: { testo: string, tipo: string } } = {};

  constructor(
    private auth: Auth,
    private http: HttpClient,
    private router: Router,
    private cdr: ChangeDetectorRef,
    private eve: EventiService
  ) {
    this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        this.caricaEventi();
      }
    });
  }

  ngOnInit() {
    this.caricaEventi();
  }

  caricaEventi() {
    this.eve.getEventi().subscribe({
      next: (data) => {
        if (Array.isArray(data)) {
          this.allEventi = data;
          this.listaEventi = [...data];
        } else {
          this.allEventi = [];
          this.listaEventi = [];
        }
        this.cdr.markForCheck();
      },
      error: (err) => {
        console.error("Errore nella chiamata getEventi:", err);
      }
    });
  }

  filtraPerNome(event: any) {
    this.searchTerm = event.target.value;
    this.applicaFiltri();
  }

  filtraPerCategoria(event: any) {
    this.selectedCategory = event.target.value;
    this.applicaFiltri();
  }

  toggleFuturi(event: any) {
    this.prossimiEventi = event.target.checked;
    this.applicaFiltri();
  }

  applicaFiltri() {
    const oggi = new Date();

    this.listaEventi = this.allEventi.filter(e => {
      const titolo = e.titolo || "";
      const matchNome = titolo.toLowerCase().includes(this.searchTerm.toLowerCase());

      const matchCat = this.selectedCategory ? e.categoria === this.selectedCategory : true;

      const matchFuturo = this.prossimiEventi ? new Date(e.dataEvento) > oggi : true;

      return matchNome && matchCat && matchFuturo;
    });

    this.cdr.markForCheck();
  }

  isCaricando: { [key:number]: boolean} = {};

prenotaEvento(evento: any) {

  if (!localStorage.getItem("token")) {

    this.messaggiPrenotazione = {
      ...this.messaggiPrenotazione,[evento.id]: {
        testo: "Devi effettuare il login per poter prenotare un evento",
        tipo: "error"
      }
    };
    this.cdr.markForCheck();
    return;
  }

  const dataEvento = new Date(evento.dataEvento);
  const oggi = new Date();

  if (dataEvento < oggi) {

    this.messaggiPrenotazione = {
      ...this.messaggiPrenotazione,
      [evento.id]: {
        testo: "Non puoi prenotare un evento già passato",
        tipo: "error"
      }
    };

    this.cdr.markForCheck();
    return;
  }

    this.isCaricando[evento.id] = true;

    this.messaggiPrenotazione[evento.id] = {testo: "", tipo: "error"};



    this.eve.prenotaEvento(evento.id, evento.dataEvento).subscribe({
      next: (response) => {
        this.messaggiPrenotazione = {
          ...this.messaggiPrenotazione,
          [evento.id]: {testo: "Prenotazione effettuata! \n Reindirizzamento in corso...", tipo: "success"}
        };
        this.cdr.markForCheck();

        setTimeout(() =>{
          this.router.navigate(["/prenotazioni"]);
        }, 2000);

      },
      error: (err) => {
        this.isCaricando[evento.id] = false;
        const msg = err.error?.message || "Errore!";
        this.messaggiPrenotazione = {
          ...this.messaggiPrenotazione, [evento.id]: {testo: msg, tipo: "error"}
        };
        this.cdr.markForCheck();
      }
    });
  }
}
