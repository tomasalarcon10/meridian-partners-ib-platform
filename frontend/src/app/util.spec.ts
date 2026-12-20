import { describe, expect, it } from 'vitest';
import { filterRows, formatValue, kpiValue, parentKey } from './util';
import { EntityMeta, Row } from './types';

const meta = { name: 'Cuenta', plural: 'cuentas', label: 'Cuenta', parent: 'Cliente', module: 'm', title: 'numero', children: [], fields: [] } as EntityMeta;
const rows: Row[] = [{ id: 1, estado: 'activa', saldo: 1000 }, { id: 2, estado: 'embargada', saldo: 3000 }];

describe('util', () => {
  it('builds the parent key from the parent entity', () => expect(parentKey(meta)).toBe('clienteId'));
  it('formats money in COP and rates as percentages', () => {
    expect(formatValue({ name: 'v', label: 'v', type: 'M' }, 1500000)).toContain('1.500.000');
    expect(formatValue({ name: 'v', label: 'v', type: 'R' }, 0.25)).toBe('25.00 %');
    expect(formatValue(undefined, null)).toBe('—');
  });
  it('filters by text and by enumerated field', () => {
    expect(filterRows(rows, 'embar').length).toBe(1);
    expect(filterRows(rows, '', 'estado', 'activa')[0].id).toBe(1);
  });
  it('aggregates KPIs', () => {
    expect(kpiValue({ label: 'n', entity: 'Cuenta', agg: 'count' }, rows)).toBe('2');
    expect(kpiValue({ label: 's', entity: 'Cuenta', field: 'saldo', agg: 'avg' }, rows)).toBe('2.000');
  });
});
