import { Component, effect, inject, input, signal, computed } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { ApiService } from '../api.service';
import { EntityMeta, Row } from '../types';
import { formatValue, parentKey } from '../util';

interface ChildBlock { meta: EntityMeta; rows: Row[]; }

@Component({
  selector: 'app-entity-detail',
  imports: [RouterLink],
  template: `
    @if (meta(); as m) {
      <nav class="small mb-2"><a [routerLink]="['/e', m.plural]">{{ m.label }}</a> / {{ id() }}</nav>
      @if (row(); as r) {
        <div class="card kpi p-4 mb-3">
          <div class="d-flex gap-4 align-items-start flex-wrap">
            @if (img(); as im) { <img class="thumb-lg" [src]="r[im.name]" alt=""> }
            <div class="me-auto">
              <h1 class="h4 fw-bold mb-1">{{ r[m.title] }}</h1>
              @if (parentMeta(); as pm) { <a class="small" [routerLink]="['/e', pm.plural, r[pkey()!]]">Ver {{ pm.label }} #{{ r[pkey()!] }}</a> }
            </div>
            @if (!api.mock) { <a class="btn btn-outline-secondary btn-sm" [href]="api.pdfUrl(m, r.id)" target="_blank" rel="noopener">PDF</a> }
          </div>
          <div class="row g-3 mt-2">
            @for (f of m.fields; track f.name) {
              @if (f.type !== 'IMG') { <div class="col-sm-6 col-lg-4"><div class="small text-secondary">{{ f.label }}</div><div class="fw-semibold">{{ fmt(f, r[f.name]) }}</div></div> }
            }
          </div>
        </div>
        <div class="calc p-3 mb-3">
          <div class="small fw-bold mb-2">Valores calculados</div>
          @for (c of calcEntries(); track c[0]) { <span class="me-4"><span class="text-secondary small">{{ c[0] }}:</span> <b>{{ c[1] }}</b></span> }
          @empty { <span class="small text-secondary">{{ api.mock ? 'Disponibles al conectar el backend.' : 'Sin valores calculados.' }}</span> }
        </div>
        @for (b of children(); track b.meta.name) {
          <div class="card kpi p-3 mb-3">
            <div class="d-flex align-items-center mb-2">
              <h2 class="h6 fw-bold mb-0 me-auto">{{ b.meta.label }} ({{ b.rows.length }})</h2>
              <a class="btn btn-sm btn-brand" [routerLink]="['/e', b.meta.plural, 'nuevo']" [queryParams]="{ parentId: r.id }">Agregar</a>
            </div>
            <div class="table-responsive"><table class="table table-sm table-hover mb-0">
              <tbody>
                @for (c of b.rows; track c.id) {
                  <tr (click)="router.navigate(['/e', b.meta.plural, c.id])">
                    @for (f of b.meta.fields.slice(0, 5); track f.name) { @if (f.type !== 'IMG') { <td>{{ fmt(f, c[f.name]) }}</td> } }
                  </tr>
                } @empty { <tr><td class="text-secondary">Sin registros.</td></tr> }
              </tbody>
            </table></div>
          </div>
        }
      } @else { <div class="text-secondary">Cargando…</div> }
    }
  `
})
export class EntityDetailComponent {
  readonly entity = input.required<string>();
  readonly id = input.required<string>();
  readonly api = inject(ApiService);
  readonly router = inject(Router);
  readonly meta = computed(() => this.api.meta(this.entity()));
  readonly parentMeta = computed(() => { const p = this.meta()?.parent; return p ? this.api.meta(p) : undefined; });
  readonly pkey = computed(() => { const m = this.meta(); return m ? parentKey(m) : null; });
  readonly img = computed(() => this.meta()?.fields.find(f => f.type === 'IMG'));
  readonly row = signal<Row | undefined>(undefined);
  readonly calc = signal<Record<string, unknown>>({});
  readonly children = signal<ChildBlock[]>([]);
  readonly calcEntries = computed(() => Object.entries(this.calc()).map(([k, v]) => [k, formatValue(undefined, v)]));
  readonly fmt = formatValue;

  constructor() {
    effect(() => {
      const m = this.meta();
      const id = Number(this.id());
      if (!m) return;
      this.row.set(undefined);
      this.api.get(m, id).subscribe(r => this.row.set(r));
      this.api.calc(m, id).subscribe(c => this.calc.set(c));
      this.children.set([]);
      for (const name of m.children) {
        const cm = this.api.meta(name)!;
        this.api.list(cm, id).subscribe(rows => this.children.update(list => [...list.filter(b => b.meta.name !== name), { meta: cm, rows }].sort((a, b) => m.children.indexOf(a.meta.name) - m.children.indexOf(b.meta.name))));
      }
    });
  }
}
