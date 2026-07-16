import {ChangeDetectionStrategy, ChangeDetectorRef, Component} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {Auth} from '../../services/authService/auth';
import {Router} from '@angular/router';
import {CommonModule} from '@angular/common';

@Component({
  selector: 'app-login',
  imports: [FormsModule,CommonModule],
  templateUrl: './login.html',
  styleUrls: ['./login.css'],
  standalone: true
})
export class Login {

  email = '';
  password = '';
  errorMessage = '';

  constructor(
    private authService: Auth,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  login() {

    this.errorMessage = '';

    this.authService.login(this.email, this.password)
      .subscribe({
        next: (res) => {



          this.authService.setToken(res.token);
          this.router.navigate(['/home']);

        },

        error: (err) => {

          this.errorMessage =
            err?.error?.message || 'Credenziali non valide';

          this.cdr.detectChanges();

          console.log("Errore gestito", this.errorMessage);

        }
      });
  }
}
