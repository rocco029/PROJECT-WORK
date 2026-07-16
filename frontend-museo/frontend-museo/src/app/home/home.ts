import {ChangeDetectorRef, Component, Inject, NgZone, OnInit, PLATFORM_ID} from '@angular/core';

import {NavigationEnd, Router, RouterLink} from '@angular/router';

import {CommonModule, isPlatformBrowser} from '@angular/common';

import {FormsModule} from '@angular/forms';

import {Auth} from '../services/authService/auth';

import {Observable} from 'rxjs';
import {RecensioniService} from '../services/recensioniService/recensioni-service';





@Component({
  selector: 'app-home',
  imports: [RouterLink, CommonModule, FormsModule],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home implements OnInit {
  recensioni$!: Observable<any[]>;
  selectedOpera: any = null;
  nuovoFeedback = { voto: 5, commento: '' };
  listaFeedback: any[] = [];
  errorMessage: string = '';

  constructor(
    private auth: Auth,
    private cdr: ChangeDetectorRef,
    @Inject(PLATFORM_ID) private platformID: Object,
    private zone: NgZone,
    private router: Router,
    private rec: RecensioniService,
  ) {
    this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        this.caricaRecensioni();
      }
    });
  }

  ngOnInit() {
    this.caricaRecensioni();
  }

  caricaRecensioni() {
    this.rec.getTutteLeRecensioni().subscribe({
      next: (data) => {
        console.log('Dati ricevuti: ', data);

        this.zone.run(() => {
          this.listaFeedback = Array.isArray(data) ? [...data] : [];
          this.cdr.markForCheck();
        });
      },
      error: (err) => {
        console.error('Errore nel caricamento: ', err);
        this.listaFeedback = [];
        this.cdr.markForCheck();
      },
    });
  }

  inviaRecensione() {
    this.rec.addRecensione(this.nuovoFeedback).subscribe(() => {
      this.caricaRecensioni();
      this.nuovoFeedback.commento = '';
    });
  }

  opereInEvidenza = [
    {
      titolo: 'Notte Stellata',
      autore: 'Van Gogh',
      img: 'assets/NS.jpg',
      descrizione:
        'Capolavoro del post-impressionismo realizzato da Vincent van Gogh nel 1889 durante il soggiorno a Saint-Rémy-de-Provence. L\'opera rappresenta un cielo notturno ricco di movimento e colore, simbolo dell\'espressività e della visione interiore dell\'artista.',
    },
    {
      titolo: 'La Gioconda',
      autore: 'Da Vinci',
      img: 'assets/gio.jfif',
      descrizione:
        "Celebre per il suo sorriso enigmatico e la tecnica dello sfumato. È considerata l'esempio supremo dell'arte rinascimentale, dove la figura umana si fonde perfettamente con un paesaggio misterioso e profondo.",
    },
    {
      titolo: 'Urlo',
      autore: 'Munch',
      img: 'assets/urlo.jfif',
      descrizione:
        "Un'icona dell'espressionismo che trasmette un senso di angoscia esistenziale. Le linee curve del cielo e del paesaggio sembrano vibrare in sintonia con il grido disperato del protagonista, simbolo del malessere dell'uomo moderno.",
    },
  ];

  openModal(opera: any) {
    this.selectedOpera = opera;
  }

  closeModal() {
    this.selectedOpera = null;
  }

  inviaFeedback() {
    this.errorMessage = '';

    const token = localStorage.getItem('token');

    if (!this.nuovoFeedback.commento || this.nuovoFeedback.commento.trim() == '') {
      this.errorMessage = 'Inserisci un commento';
      return;
    }

    if (!token) {
      this.errorMessage = "Effettua l'accesso per inviare una recensione";
    }

    this.rec.addRecensione(this.nuovoFeedback).subscribe({
      next: () => {
        this.nuovoFeedback = { voto: 5, commento: '' };
        this.caricaRecensioni();
      },

      error: (err) => {
        this.errorMessage = 'Errore: non è stato possibile inviare la recensione';
      },
    });
  }

  elimina(id: number) {
    if (confirm('Sei sicuro di voler eliminare questa recensione?')) {
      this.rec.eliminaRecensione(id).subscribe({
        next: () => {
          console.log('Recensione eliminata!');
          this.caricaRecensioni();
        },

        error: (err) => {
          console.error("Errore durante l'eliminazione", err);
          alert('Non hai i permessi o si è verificato un errore.');
        },
      });
    }
  }

  isAdmin(): boolean {
    if (isPlatformBrowser(this.platformID)) {
      return localStorage.getItem('ruolo') === 'ADMIN';
    }
    return false;
  }

  onInputTyping() {
    if (this.errorMessage) this.errorMessage = '';
  }
}



