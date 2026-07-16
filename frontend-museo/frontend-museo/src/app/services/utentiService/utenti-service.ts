import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class UtentiService {

  constructor(private http: HttpClient) {
  }


  getAllUtenti(): Observable<any[]>{
    return this.http.get<any[]>('http://localhost:8080/utenti');
  }

  deleteUtente(id: number): Observable<void> {
    return this.http.delete<void>(`http://localhost:8080/utenti/${id}`);
  }

  modificaUtente(id: number, data: any): Observable<UtentiService> {
    return this.http.put<UtentiService>(`http://localhost:8080/utenti/${id}`, data);
  }

  aggiungiUtente(user: any) {
    return this.http.post("http://localhost:8080/utenti", user);
  }





}
