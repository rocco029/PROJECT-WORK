import {ChangeDetectorRef, Component, Inject, Injectable, OnInit} from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import {HttpClient} from '@angular/common/http';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';
import {Auth} from '../services/authService/auth';
import {BehaviorSubject, filter, Observable, switchMap, take} from 'rxjs';
import {RouterLink} from '@angular/router';
import {PrenotazioniService} from '../services/prenotazioniService/prenotazioni-service';
import {JwtService} from '../services/authService/jwt-service';

@Component({
  selector: 'app-prenotazioni',
  imports: [CommonModule,RouterLink],
  templateUrl: './prenotazioni.html',
  styleUrl: './prenotazioni.css',
  standalone: true,
})

export class Prenotazioni implements OnInit {

  ruolo: string = "";
  prenotazioni: any[] = [];
  listaPrenotazioni2$!: Observable<any[]>;

  private refreshTrigger = new BehaviorSubject<void>(undefined);

  listaPrenotazioni$ = this.refreshTrigger.pipe(
    switchMap(() => this.pre.getAllPrenotazioniConDettagli())
  );



  constructor(
    private http: HttpClient,
    private auth: Auth,
    private pre: PrenotazioniService,
    private jwt: JwtService,
    private cdr: ChangeDetectorRef
  ) {
  }



  ngOnInit() {
    this.ruolo = this.jwt.getRuolo();
    this.listaPrenotazioni2$ = this.pre.getAllPrenotazioni();
  }


  caricaPrenotazioni() {
    this.pre.getAllPrenotazioni().subscribe({
      next: (data) => {
        this.prenotazioni = [...data];
        this.cdr.markForCheck();
      },
      error: (err) => {
        console.error("Errore caricamento prenotazioni:", err);
      }
    });
  }

  elimina(id: number) {
    if (confirm('Sei sicuro di voler cancellare questa prenotazione?')) {
      this.pre.deletePrenotazione(id).subscribe({
        next: () => {
          console.log("Cancellazione avvenuta con successo");
          this.refreshTrigger.next();
        },
        error: (err) => {
          console.error("Errore durante la cancellazione:", err);
          alert("Errore durante l'eliminazione. Controlla la console.");
        }
      });

    }
  }

}

