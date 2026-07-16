import { Routes } from '@angular/router';
import {Home} from './home/home';
import {Login} from './auth/login/login';
import {AuthGuard} from './guards/auth-guard';
import {Register} from './auth/register/register';
import {Prenotazioni} from './prenotazioni/prenotazioni';
import {Eventi} from './eventi/eventi';
import {Admin} from './admin/admin';
import {Dashboard} from './dashboard/dashboard';

export const routes: Routes = [
  {path: '', redirectTo: 'home', pathMatch: 'full'},
  {path: "home", component: Home },
  {path: "login", component: Login },
  {path: "register", component: Register },
  {path:"prenotazioni", component: Prenotazioni},
  {path: "eventi", component: Eventi},
  {path: "admin", component: Admin},
  {path: "dashboard", component: Dashboard}

];


