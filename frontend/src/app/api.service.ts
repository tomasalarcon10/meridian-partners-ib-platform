import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map, of } from 'rxjs';
import { environment } from '../environments/environment';
import { ENTITIES } from './meta';
import { EntityMeta, Row } from './types';
import { parentKey } from './util';
import { ToastService } from './toast.service';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  private toast = inject(ToastService);
  readonly mock = environment.mock;

  meta(nameOrPlural: string): EntityMeta | undefined {
    return ENTITIES.find(e => e.plural === nameOrPlural || e.name === nameOrPlural);
  }

  listUrl(meta: EntityMeta): string {
    return this.mock ? `seed/${meta.plural}.json` : `${environment.apiUrl}/${meta.plural}`;
  }

  list(meta: EntityMeta, parentId?: number): Observable<Row[]> {
    const key = parentKey(meta);
    if (this.mock) return this.http.get<Row[]>(this.listUrl(meta)).pipe(map(rs => parentId && key ? rs.filter(r => r[key] === parentId) : rs));
    return this.http.get<Row[]>(this.listUrl(meta) + (parentId ? `?parentId=${parentId}` : ''));
  }

  get(meta: EntityMeta, id: number): Observable<Row | undefined> {
    if (this.mock) return this.list(meta).pipe(map(rs => rs.find(r => r.id === id)));
    return this.http.get<Row>(`${environment.apiUrl}/${meta.plural}/${id}`);
  }

  calc(meta: EntityMeta, id: number): Observable<Record<string, unknown>> {
    return this.mock ? of({}) : this.http.get<Record<string, unknown>>(`${environment.apiUrl}/${meta.plural}/${id}/calc`);
  }

  create(meta: EntityMeta, body: Record<string, unknown>): Observable<Row> {
    if (this.mock) {
      this.toast.show('Modo demo: el registro no se guarda (conecta el backend)', 'info');
      return of({ ...body, id: 1 } as Row);
    }
    return this.http.post<Row>(`${environment.apiUrl}/${meta.plural}`, body);
  }

  remove(meta: EntityMeta, id: number): Observable<unknown> {
    return this.http.delete(`${environment.apiUrl}/${meta.plural}/${id}`);
  }

  pdfUrl(meta: EntityMeta, id: number): string {
    return `${environment.apiUrl}/${meta.plural}/${id}/pdf`;
  }
}
