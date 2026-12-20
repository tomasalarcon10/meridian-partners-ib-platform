import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-not-found',
  imports: [RouterLink],
  template: `<div class="text-center py-5"><h1 class="display-5 fw-bold">404</h1><p class="text-secondary">Esta página no existe.</p><a class="btn btn-brand" routerLink="/">Volver al inicio</a></div>`
})
export class NotFoundComponent {}
