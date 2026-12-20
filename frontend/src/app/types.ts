export interface FieldMeta { name: string; label: string; type: string; options?: string[]; }
export interface EntityMeta {
  name: string; plural: string; label: string; parent: string | null; module: string; title: string; children: string[]; fields: FieldMeta[];
}
export interface ModuleMeta { key: string; name: string; desc: string; root: string; }
export interface Brand { title: string; tagline: string; context: string; color: string; accent: string; }
export interface Kpi { label: string; entity: string; field?: string; agg: 'count' | 'sum' | 'avg'; money?: boolean; }
export type Row = Record<string, unknown> & { id: number };
