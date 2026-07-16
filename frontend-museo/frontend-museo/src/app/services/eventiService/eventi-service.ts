import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class EventiService {

  constructor(private http: HttpClient) { }


  aggiungiEvento(evento: any) {
    return this.http.post("http://localhost:8080/eventi", evento);
  }

  modificaEvento(id: number, evento: any) {
    return this.http.put(`http://localhost:8080/eventi/${id}`, evento);
  }

  eliminaEvento(id: number) {
    return this.http.delete(`http://localhost:8080/eventi/${id}`);
  }

  prenotaEvento(eventoId: number, dataEvento: string): Observable<any> {

    const data = new Date(dataEvento).toISOString().split('T')[0];
    return this.http.post(`http://localhost:8080/prenotazioni`, { eventoId, dataPrenotazione: data });
  }

  getEventi() {
    return this.http.get<any[]>("http://localhost:8080/eventi");
  }

}
