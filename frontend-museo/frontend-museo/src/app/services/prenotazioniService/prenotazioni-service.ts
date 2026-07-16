import { Injectable } from '@angular/core';
import {forkJoin, map, Observable} from 'rxjs';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Prenotazione} from '../../admin/admin';

@Injectable({
  providedIn: 'root',
})
export class PrenotazioniService {


  constructor(private http: HttpClient) { }

  private getHeaders(): HttpHeaders {
    const token = localStorage.getItem("token");

    if (!token) {
      return new HttpHeaders({ 'Content-Type': 'application/json' });
    }

    return new HttpHeaders({
      'Authorization': `Bearer ${token}`,
      'Content-Type': 'application/json',
    });
  }


  creaPrenotazione(prenotazione: any) {
    return this.http.post(`http://localhost:8080/prenotazioni`, prenotazione);
  }

  getAllPrenotazioni(): Observable<any[]> {

    return this.http.get<any[]>("http://localhost:8080/prenotazioni",
      {headers: this.getHeaders()});
  }


  getAllPrenotazioniAdmin(): Observable<Prenotazione[]> {
    return this.http.get<Prenotazione[]>('http://localhost:8080/prenotazioni/admin');
  }

  getAllPrenotazioniConDettagli(): Observable<any[]> {

    return forkJoin({
      prenotazioni: this.http.get<any[]>('http://localhost:8080/prenotazioni', {headers: this.getHeaders()}),
      eventi: this.http.get<any[]>('http://localhost:8080/eventi', {headers: this.getHeaders()}),
    }).pipe(
      map(result => {
        return (result.prenotazioni || []).map(p => ({
          ...p,
          evento: (result.eventi || []).find(e => e.id === p.eventoId) || {titolo: "Evento non trovato"}
        }));
      })
    );
  }


  deletePrenotazione(id: number): Observable<void> {
    const token = localStorage.getItem("token");
    const headers = { 'Authorization': `Bearer ${token}` };
    return this.http.delete<void>(`http://localhost:8080/prenotazioni/${id}`, {headers});
  }

  modificaPrenotazione(id:number, dto: any ): Observable<Prenotazione> {
    return this.http.put<Prenotazione>(`http://localhost:8080/prenotazioni/${id}`,dto);
  }




}
