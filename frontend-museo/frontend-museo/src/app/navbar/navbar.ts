import { Component, OnInit } from '@angular/core';
import {Router, RouterLink} from '@angular/router';
import { Auth } from '../services/authService/auth';
import { CommonModule } from '@angular/common';
import {JwtService} from '../services/authService/jwt-service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, CommonModule],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class Navbar  {

  loggedIn$;


  constructor(public auth: Auth,
              public jwt: JwtService,
              private router: Router) {
    this.loggedIn$ = this.auth.loggedIn$;
  }


  logout(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
}
