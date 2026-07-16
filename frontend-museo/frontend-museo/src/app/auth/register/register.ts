import {ChangeDetectorRef, Component, inject} from '@angular/core';
import {Auth} from '../../services/authService/auth';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';
import {Router, RouterLink} from '@angular/router';

@Component({
  selector: 'app-register',
  imports: [CommonModule,FormsModule,RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {

  serverErrorMessage: string = "";

  nome = "";
  cognome = "";
  email = "";
  password = "";

  private auth = inject(Auth);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);



  constructor() {}

  onSubmit() {

    this.serverErrorMessage = "";

    const userData = {
      nome: this.nome,
      cognome: this.cognome,
      email: this.email,
      password: this.password
    };


    this.auth.register(userData).subscribe({
      next: (res: any) => {
        console.log("Registrato con successo");

        this.auth.login(this.email, this.password).subscribe({
          next: (loginRes) => {
            if (loginRes && loginRes.token) {
              this.auth.setToken(loginRes.token);
            }
            this.router.navigate(['/home']);
          }
        });
      },
      error: (err: any) => {
        if (err.status === 409) {
          this.serverErrorMessage = "Email già registrata";
          this.cdr.detectChanges();
        } else {
          this.serverErrorMessage = "Si è verificato un errore, riprova più tardi";
      }
      }
    });
  }
}
