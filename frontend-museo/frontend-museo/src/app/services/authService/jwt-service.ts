import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Auth} from './auth';

@Injectable({
  providedIn: 'root',
})
export class JwtService {

  constructor(private auth: Auth){}

  private decode(token: string): any {
    try {
      const base64Url = token.split('.')[1];
      const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');

      const jsonPayload = decodeURIComponent(
        atob(base64)
          .split('')
          .map(c => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
          .join('')
      );

      return JSON.parse(jsonPayload);
    } catch (e) {
      return null;
    }
  }

  getPayload(): any {
    const token = this.auth.getToken();
    if (!token) return null;

    return this.decode(token);
  }

  getRuolo(): string {
    const payload = this.getPayload();
    return payload?.role || "";
  }

  isAdmin(): boolean {
    return this.getRuolo() === 'ADMIN';
  }
}
