import { Component, inject } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { BRAND, MODULES } from './meta';
import { ToastService } from './toast.service';
import { ApiService } from './api.service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <nav class="navbar navbar-expand-lg app-nav px-3">
      <a class="navbar-brand fw-bold" routerLink="/"><span class="navbar-brand-dot"></span>{{ brand.title }}</a>
      <div class="navbar-nav flex-wrap">
        @for (m of modules; track m.key) {
          <a class="nav-link" [routerLink]="['/e', plural(m.root)]" routerLinkActive="active">{{ m.name }}</a>
        }
      </div>
      @if (api.mock) { <span class="badge text-bg-warning ms-auto">Demo</span> }
    </nav>
    <main class="container-xl py-4"><router-outlet /></main>
    <div class="toast-box">
      @for (t of toasts.toasts(); track t.id) {
        <div class="alert alert-{{ t.kind }} shadow-sm py-2 d-flex justify-content-between" role="alert">
          <span>{{ t.text }}</span><button type="button" class="btn-close ms-3" (click)="toasts.dismiss(t.id)"></button>
        </div>
      }
    </div>
  `
})
export class AppComponent {
  readonly brand = BRAND;
  readonly modules = MODULES;
  readonly toasts = inject(ToastService);
  readonly api = inject(ApiService);

  plural(name: string): string {
    return this.api.meta(name)?.plural ?? '';
  }
}
