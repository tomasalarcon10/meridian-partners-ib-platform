import { Component, OnInit, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { forkJoin } from 'rxjs';
import { ApiService } from '../api.service';
import { BRAND, KPIS, MODULES } from '../meta';
import { kpiValue } from '../util';

@Component({
  selector: 'app-home',
  template: `
    <section class="hero p-4 p-md-5 mb-4">
      <h1 class="fw-bold">{{ brand.title }}</h1>
      <p class="lead mb-1">{{ brand.tagline }}</p>
      <p class="opacity-75 mb-0" style="max-width: 900px">{{ brand.context }}</p>
    </section>
    <div class="row g-3 mb-4">
      @for (k of kpis; track k.label; let i = $index) {
        <div class="col-6 col-lg-3"><div class="card kpi p-3"><div class="text-secondary small">{{ k.label }}</div><div class="value">{{ values()[i] ?? '…' }}</div></div></div>
      }
    </div>
    <h2 class="h5 mb-3">Módulos</h2>
    <div class="row g-3">
      @for (m of modules; track m.key) {
        <div class="col-md-6 col-xl-4">
          <div class="card card-module h-100 p-3" (click)="open(m.root)" (keyup.enter)="open(m.root)" tabindex="0">
            <h3 class="h6 fw-bold">{{ m.name }}</h3><p class="small text-secondary mb-0">{{ m.desc }}</p>
          </div>
        </div>
      }
    </div>
  `
})
export class HomeComponent implements OnInit {
  private api = inject(ApiService);
  private router = inject(Router);
  readonly brand = BRAND;
  readonly modules = MODULES;
  readonly kpis = KPIS;
  readonly values = signal<string[]>([]);

  ngOnInit(): void {
    forkJoin(this.kpis.map(k => this.api.list(this.api.meta(k.entity)!))).subscribe(lists => this.values.set(lists.map((rows, i) => kpiValue(this.kpis[i], rows))));
  }

  open(root: string): void {
    this.router.navigate(['/e', this.api.meta(root)?.plural]);
  }
}
