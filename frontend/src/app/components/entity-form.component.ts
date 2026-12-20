import { Component, computed, effect, inject, input } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { ApiService } from '../api.service';
import { FieldMeta } from '../types';
import { inputType, parentKey } from '../util';

@Component({
  selector: 'app-entity-form',
  imports: [ReactiveFormsModule, RouterLink],
  template: `
    @if (meta(); as m) {
      <nav class="small mb-2"><a [routerLink]="['/e', m.plural]">{{ m.label }}</a> / nuevo</nav>
      <div class="card kpi p-4">
        <h1 class="h5 fw-bold mb-3">Nuevo registro: {{ m.label }}</h1>
        <form [formGroup]="form" (ngSubmit)="save()" class="row g-3">
          @if (pkey(); as pk) {
            <div class="col-md-4"><label class="form-label small">{{ m.parent }} (id)</label><input class="form-control" type="number" [formControlName]="pk"></div>
          }
          @for (f of m.fields; track f.name) {
            <div class="col-md-4">
              <label class="form-label small" [for]="f.name">{{ f.label }}</label>
              @if (f.type === 'E') {
                <select class="form-select" [id]="f.name" [formControlName]="f.name">@for (o of f.options; track o) { <option [value]="o">{{ o }}</option> }</select>
              } @else if (f.type === 'B') {
                <div class="form-check"><input class="form-check-input" type="checkbox" [id]="f.name" [formControlName]="f.name"></div>
              } @else if (f.type === 'T') {
                <textarea class="form-control" rows="2" [id]="f.name" [formControlName]="f.name"></textarea>
              } @else {
                <input class="form-control" [id]="f.name" [type]="type(f)" [formControlName]="f.name" [class.is-invalid]="invalid(f.name)">
              }
              @if (invalid(f.name)) { <div class="invalid-feedback d-block">Campo obligatorio</div> }
            </div>
          }
          <div class="col-12"><button class="btn btn-brand" type="submit" [disabled]="form.invalid">Guardar</button></div>
        </form>
      </div>
    }
  `
})
export class EntityFormComponent {
  readonly entity = input.required<string>();
  readonly parentId = input<string>();
  private api = inject(ApiService);
  private router = inject(Router);
  readonly meta = computed(() => this.api.meta(this.entity()));
  readonly pkey = computed(() => { const m = this.meta(); return m ? parentKey(m) : null; });
  form = new FormGroup<Record<string, FormControl>>({});
  readonly type = inputType;

  constructor() {
    effect(() => {
      const m = this.meta();
      if (!m) return;
      const g: Record<string, FormControl> = {};
      for (const f of m.fields) g[f.name] = new FormControl(this.initial(f), f.type === 'B' || f.type === 'T' ? [] : [Validators.required]);
      const pk = this.pkey();
      if (pk) g[pk] = new FormControl(this.parentId() ? Number(this.parentId()) : null, [Validators.required]);
      this.form = new FormGroup(g);
    });
  }

  private initial(f: FieldMeta): unknown {
    if (f.type === 'E') return f.options?.[0] ?? '';
    if (f.type === 'B') return false;
    if (f.type === 'IMG') return '/img/' + (this.meta()!.name.charAt(0).toLowerCase() + this.meta()!.name.slice(1)) + '-1.svg';
    return null;
  }

  invalid(name: string): boolean {
    const c = this.form.get(name);
    return !!c && c.invalid && c.touched;
  }

  save(): void {
    const m = this.meta();
    if (!m || this.form.invalid) return;
    this.api.create(m, this.form.getRawValue()).subscribe(r => this.router.navigate(['/e', m.plural, r.id]));
  }
}
