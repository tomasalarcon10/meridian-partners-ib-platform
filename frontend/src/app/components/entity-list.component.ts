import { Component, computed, inject, input, signal } from '@angular/core';
import { httpResource } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';
import { ApiService } from '../api.service';
import { Row } from '../types';
import { filterRows, formatValue } from '../util';

@Component({
  selector: 'app-entity-list',
  imports: [RouterLink],
  template: `
    @if (meta(); as m) {
      <div class="d-flex flex-wrap align-items-center gap-2 mb-3">
        <h1 class="h4 mb-0 me-auto">{{ m.label }} <span class="badge badge-soft">{{ rows().length }}</span></h1>
        <input class="form-control" style="max-width: 240px" placeholder="Buscar…" [value]="text()" (input)="text.set($any($event.target).value)">
        @if (enumField(); as ef) {
          <select class="form-select" style="max-width: 200px" (change)="enumValue.set($any($event.target).value)">
            <option value="">{{ ef.label }}: todos</option>
            @for (o of ef.options; track o) { <option [value]="o">{{ o }}</option> }
          </select>
        }
        @if (!m.parent) { <a class="btn btn-brand" [routerLink]="['/e', m.plural, 'nuevo']">Nuevo</a> }
      </div>
      @if (resource.isLoading()) { <div class="text-secondary">Cargando…</div> }
      @if (resource.error()) { <div class="alert alert-warning">No se pudo cargar la información.</div> }
      <div class="card kpi"><div class="table-responsive">
        <table class="table table-hover align-middle mb-0">
          <thead><tr>@if (img()) { <th></th> } @for (f of cols(); track f.name) { <th class="small text-secondary">{{ f.label }}</th> }</tr></thead>
          <tbody>
            @for (r of rows(); track r.id) {
              <tr (click)="router.navigate(['/e', m.plural, r.id])">
                @if (img(); as im) { <td><img class="thumb" [src]="r[im.name]" alt=""></td> }
                @for (f of cols(); track f.name) { <td>{{ fmt(f, r[f.name]) }}</td> }
              </tr>
            } @empty { <tr><td class="text-secondary p-4">Sin registros.</td></tr> }
          </tbody>
        </table>
      </div></div>
    } @else { <div class="alert alert-danger">Módulo no encontrado.</div> }
  `
})
export class EntityListComponent {
  readonly entity = input.required<string>();
  readonly router = inject(Router);
  private api = inject(ApiService);
  readonly meta = computed(() => this.api.meta(this.entity()));
  readonly resource = httpResource<Row[]>(() => { const m = this.meta(); return m ? this.api.listUrl(m) : undefined; });
  readonly text = signal('');
  readonly enumValue = signal('');
  readonly img = computed(() => this.meta()?.fields.find(f => f.type === 'IMG'));
  readonly enumField = computed(() => this.meta()?.fields.find(f => f.type === 'E'));
  readonly cols = computed(() => (this.meta()?.fields ?? []).filter(f => f.type !== 'IMG' && f.type !== 'T').slice(0, 6));
  readonly rows = computed(() => filterRows(this.resource.value() ?? [], this.text(), this.enumField()?.name, this.enumValue()));
  readonly fmt = formatValue;
}
