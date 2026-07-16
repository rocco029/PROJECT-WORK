import {Inject, Injectable, PLATFORM_ID} from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {isPlatformBrowser} from '@angular/common';
import {BehaviorSubject, forkJoin, map, Observable, of} from 'rxjs';
import {catchError} from 'rxjs'
import {Prenotazione, Utente} from '../../admin/admin';

@Injectable({
  providedIn: 'root',
})
export class Auth {

  private baseUrl: string = "http://localhost:8080/auth";
  private registrationUrl: string = "http://localhost:8080/auth/register";
  private isBrowser: boolean;

  private loggedInSubject = new BehaviorSubject<boolean>(false);
  loggedIn$ = this.loggedInSubject.asObservable();

  private utenteSubject = new BehaviorSubject<any>(null);
  utente$ = this.utenteSubject.asObservable();

  public token$ = new BehaviorSubject<string | null>(this.getInitialToken());




  constructor(
    private http: HttpClient,
    @Inject(PLATFORM_ID) private platformId: object
  ) {

    this.isBrowser = isPlatformBrowser(this.platformId);

    if (this.isBrowser) {
      this.loggedInSubject.next(!!localStorage.getItem("token"));

      const savedUser = localStorage.getItem("user");
      if (savedUser) {
        try {
          this.utenteSubject.next(JSON.parse(savedUser));
        } catch (e) {
          console.error("Errore nel parsing dei dati utente", e);
        }

      }

    }
  }

  login(email: string, password: string) {

    return this.http.post<any>(`${this.baseUrl}/login`, {
      email,
      password
    })

  }

  register (userData: any) {
    return this.http.post(this.registrationUrl, userData);
  }

  logout(): void {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.removeItem("token");
      this.loggedInSubject.next(false);
    }
  }



  setToken(token: string){
    if(isPlatformBrowser(this.platformId)){
      localStorage.setItem('token', token);
      this.token$.next(token);
      this.loggedInSubject.next(true);

      try {
        const base64Url = token.split('.')[1];
        let base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');

        while (base64.length % 4 !== 0) {
          base64 += '=';
        }

        const payload = JSON.parse(window.atob(base64));
        console.log("Token decodificato con successo, ruolo:", payload.role);
      } catch (e) {
        console.error("Errore nella decodifica del token:", e);
      }
    }
  }

  getToken(): string | null {

    if (this.isBrowser) {
      return localStorage.getItem("token");
    }
    return null;
  }

  private getInitialToken(): string | null {
    if (this.isBrowser) {
      return localStorage.getItem("token");
    }
    return null;
  }

  salvaDatiUtente(dati: any){
    localStorage.setItem("user", JSON.stringify(dati));
    this.utenteSubject.next(dati);
  }

  updateUser(data: any) {
    this.utenteSubject.next(data);
  }











}
