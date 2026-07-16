import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
import {provideRouter, withRouterConfig} from '@angular/router';
import {provideHttpClient, withFetch, withInterceptorsFromDi} from '@angular/common/http';
import {HTTP_INTERCEPTORS} from '@angular/common/http';
import {JwtInterceptor} from './interceptors/jwt-interceptor';

import { routes } from './app.routes';
import localeIt from '@angular/common/locales/it';
import {registerLocaleData} from '@angular/common';

registerLocaleData(localeIt, 'it-IT');



export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes,
      withRouterConfig({
        onSameUrlNavigation: 'reload'
      })),
    provideHttpClient(),
    provideHttpClient(withInterceptorsFromDi()),
    provideHttpClient(withFetch()),
    {
      provide: HTTP_INTERCEPTORS,
      useClass: JwtInterceptor,
      multi: true
    }
  ]



};
