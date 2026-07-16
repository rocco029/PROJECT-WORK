import { Injectable } from '@angular/core';
import {HttpInterceptor, HttpRequest, HttpHandler, HttpErrorResponse} from '@angular/common/http';
import { Auth } from '../services/authService/auth';
import {catchError, throwError} from 'rxjs';
import {Router} from '@angular/router';

@Injectable()
export class JwtInterceptor implements HttpInterceptor {

  constructor(
    private authService: Auth,
    private router: Router
  ) {}

  intercept(req: HttpRequest<any>, next: HttpHandler){
    if (typeof window === 'undefined') {
      return next.handle(req);
    }

    if(req.method === 'OPTIONS'){
      return next.handle(req);
    }


      const token = this.authService.getToken();
      let clonedReq: HttpRequest<any> = req;


    if (token) {

        const cleanToken = token.replace(/^"|"$/g, '');
        clonedReq = req.clone({
          setHeaders: {
            Authorization: `Bearer ${cleanToken}`
          }
        });
      }
    return next.handle(clonedReq).pipe(
      catchError((error: HttpErrorResponse) => {

        if (error.status === 401) {

          this.authService.logout();

          this.router.navigate(['/login']);
        }

        return throwError(() => error);
      })
    );
  }
}


