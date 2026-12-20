import { EntityMeta, FieldMeta, Kpi, Row } from './types';

const COP = new Intl.NumberFormat('es-CO', { style: 'currency', currency: 'COP', maximumFractionDigits: 0 });

export function parentKey(meta: EntityMeta): string | null {
  return meta.parent ? meta.parent.charAt(0).toLowerCase() + meta.parent.slice(1) + 'Id' : null;
}

export function formatValue(f: FieldMeta | undefined, v: unknown): string {
  if (v === null || v === undefined || v === '') return '—';
  const t = f?.type;
  if (t === 'M') return COP.format(Number(v));
  if (t === 'R') return (Number(v) * 100).toFixed(2) + ' %';
  if (t === 'B') return v ? 'Sí' : 'No';
  if (t === 'TS') return String(v).replace('T', ' ').slice(0, 16);
  if (typeof v === 'number') return Number.isInteger(v) && Math.abs(v) < 10000 ? String(v) : v.toLocaleString('es-CO');
  return String(v);
}

export function filterRows(rows: Row[], text: string, field?: string, value?: string): Row[] {
  const q = text.trim().toLowerCase();
  return rows.filter(r => (!q || Object.values(r).some(v => String(v ?? '').toLowerCase().includes(q))) && (!field || !value || r[field] === value));
}

export function kpiValue(k: Kpi, rows: Row[]): string {
  if (k.agg === 'count') return rows.length.toLocaleString('es-CO');
  const vals = rows.map(r => Number(r[k.field ?? ''] ?? 0));
  const total = vals.reduce((a, b) => a + b, 0);
  const v = k.agg === 'sum' ? total : vals.length ? total / vals.length : 0;
  return k.money ? COP.format(v) : v.toLocaleString('es-CO', { maximumFractionDigits: 2 });
}

export function inputType(f: FieldMeta): string {
  return ({ I: 'number', L: 'number', M: 'number', R: 'number', N: 'number', D: 'date', TS: 'datetime-local' } as Record<string, string>)[f.type] ?? 'text';
}
