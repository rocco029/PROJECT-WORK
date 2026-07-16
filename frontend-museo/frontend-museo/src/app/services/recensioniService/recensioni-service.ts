import { Injectable } from '@angular/core';
import {Observable} from 'rxjs';
import {HttpClient} from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class RecensioniService {

  constructor(private http: HttpClient) { }

  private recensioniUrl: string = "http://localhost:8080/recensioni";



  getTutteLeRecensioni(): Observable<any[]> {
    return this.http.get<any[]>(this.recensioniUrl);
  }

  addRecensione(recensione: {voto: number, commento: string}): Observable<any>{
    return this.http.post<any>(`${this.recensioniUrl}/nuovaRecensione`, recensione);
  }

  eliminaRecensione(id: number): Observable<void> {
    return this.http.delete<void>(`${this.recensioniUrl}/${id}`);
  }

  modificaRecensione(id: number, recensione: any): Observable<any> {
    return this.http.put<any>(`${this.recensioniUrl}/${id}`, recensione);
  }



}
