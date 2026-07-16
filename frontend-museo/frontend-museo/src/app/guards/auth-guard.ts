import { Injectable } from '@angular/core';
import {CanActivate, Router, UrlTree} from '@angular/router';
import { Auth } from '../services/authService/auth';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {

  constructor(
    private router: Router,
    private auth: Auth
  ) {
  }

  canActivate(): boolean | UrlTree {

    if (typeof window === 'undefined') {
      return this.router.createUrlTree(['/login']);
    }

    const token = this.auth.getToken();

    if (!token) {
      return this.router.createUrlTree(['/login']);
    }

    return true;
  }
}
