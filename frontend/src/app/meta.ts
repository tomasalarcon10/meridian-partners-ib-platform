// Generated from the project specification: entities, fields, modules and KPIs drive every screen.
import { Brand, EntityMeta, Kpi, ModuleMeta } from './types';

export const BRAND: Brand = {
  "title": "Meridian Partners",
  "tagline": "Banca de inversión y consultoría financiera: mandatos, valoración, compradores y data room sin filtraciones.",
  "context": "Boutique de M&A con oficinas en Bogotá y Ciudad de México, 30 banqueros y más de 70 transacciones cerradas. Antes: deals en correos, compradores en Excel y documentos por enlaces sin control. Ahora: cada mandato controlado de principio a fin.",
  "color": "#14213D",
  "accent": "#C9A227"
};

export const MODULES: ModuleMeta[] = [
  {
    "key": "mandatos",
    "name": "Clientes y mandatos",
    "desc": "Clientes, mandatos con su honorario de éxito esperado e hitos del proceso.",
    "root": "Cliente"
  },
  {
    "key": "valoracion",
    "name": "Valoración",
    "desc": "DCF y comparables del universo de 85 empresas, escenarios y rango consolidado.",
    "root": "Valoracion"
  },
  {
    "key": "contrapartes",
    "name": "Contrapartes",
    "desc": "Lista de compradores, interacciones del embudo y ofertas.",
    "root": "Contraparte"
  },
  {
    "key": "dataroom",
    "name": "Data room",
    "desc": "Carpetas, documentos con permisos y registro de cada apertura o descarga.",
    "root": "Carpeta"
  },
  {
    "key": "equipo",
    "name": "Equipo y rentabilidad",
    "desc": "Banqueros, asignaciones, horas registradas, carga y alertas de presupuesto.",
    "root": "Banquero"
  }
];

export const ENTITIES: EntityMeta[] = [
  {
    "name": "Cliente",
    "plural": "clientes",
    "label": "Cliente",
    "parent": null,
    "module": "mandatos",
    "title": "razonSocial",
    "children": [
      "Mandato"
    ],
    "fields": [
      {
        "name": "razonSocial",
        "label": "Razón social",
        "type": "S"
      },
      {
        "name": "nit",
        "label": "NIT",
        "type": "S"
      },
      {
        "name": "logo",
        "label": "Logo",
        "type": "IMG"
      },
      {
        "name": "sector",
        "label": "Sector",
        "type": "S"
      },
      {
        "name": "pais",
        "label": "País",
        "type": "E",
        "options": [
          "Colombia",
          "México",
          "Perú",
          "Chile"
        ]
      },
      {
        "name": "ingresosAnuales",
        "label": "Ingresos anuales aproximados",
        "type": "M"
      },
      {
        "name": "contacto",
        "label": "Contacto principal",
        "type": "S"
      },
      {
        "name": "coincidenciasResueltas",
        "label": "Coincidencias SARLAFT resueltas",
        "type": "B"
      }
    ]
  },
  {
    "name": "Mandato",
    "plural": "mandatos",
    "label": "Mandato",
    "parent": "Cliente",
    "module": "mandatos",
    "title": "nombreClave",
    "children": [
      "Hito",
      "Valoracion",
      "Contraparte",
      "Carpeta"
    ],
    "fields": [
      {
        "name": "nombreClave",
        "label": "Nombre clave",
        "type": "S"
      },
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "sell-side",
          "buy-side",
          "levantamiento de capital",
          "consultoría"
        ]
      },
      {
        "name": "fechaFirma",
        "label": "Fecha de firma",
        "type": "D"
      },
      {
        "name": "valorEmpresaEsperado",
        "label": "Valor de empresa esperado",
        "type": "M"
      },
      {
        "name": "retainerMensual",
        "label": "Honorario fijo mensual (retainer)",
        "type": "M"
      },
      {
        "name": "porcentajeExito",
        "label": "Honorario de éxito (%)",
        "type": "R"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "firmado",
          "pitch",
          "en mercado",
          "en negociación",
          "cerrado",
          "caído"
        ]
      }
    ]
  },
  {
    "name": "Hito",
    "plural": "hitos",
    "label": "Hito",
    "parent": "Mandato",
    "module": "mandatos",
    "title": "nombre",
    "children": [],
    "fields": [
      {
        "name": "nombre",
        "label": "Nombre",
        "type": "S"
      },
      {
        "name": "fechaObjetivo",
        "label": "Fecha objetivo",
        "type": "D"
      },
      {
        "name": "fechaReal",
        "label": "Fecha real",
        "type": "D"
      },
      {
        "name": "responsable",
        "label": "Responsable",
        "type": "S"
      }
    ]
  },
  {
    "name": "Valoracion",
    "plural": "valoraciones",
    "label": "Valoración",
    "parent": "Mandato",
    "module": "valoracion",
    "title": "metodologia",
    "children": [
      "Escenario",
      "EmpresaComparable"
    ],
    "fields": [
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "metodologia",
        "label": "Metodología",
        "type": "E",
        "options": [
          "DCF",
          "comparables",
          "transacciones precedentes",
          "LBO"
        ]
      },
      {
        "name": "numeroVersion",
        "label": "Versión",
        "type": "I"
      },
      {
        "name": "analista",
        "label": "Analista",
        "type": "S"
      },
      {
        "name": "ebitdaBase",
        "label": "EBITDA base",
        "type": "M"
      },
      {
        "name": "crecimiento",
        "label": "Crecimiento",
        "type": "R"
      },
      {
        "name": "wacc",
        "label": "WACC",
        "type": "R"
      },
      {
        "name": "g",
        "label": "Crecimiento a perpetuidad (g)",
        "type": "R"
      },
      {
        "name": "multiplo",
        "label": "Múltiplo EV/EBITDA",
        "type": "N"
      },
      {
        "name": "publicada",
        "label": "Publicada al cliente",
        "type": "B"
      },
      {
        "name": "revisadaPor",
        "label": "Revisada por",
        "type": "S"
      }
    ]
  },
  {
    "name": "Escenario",
    "plural": "escenarios",
    "label": "Escenario",
    "parent": "Valoracion",
    "module": "valoracion",
    "title": "nombre",
    "children": [],
    "fields": [
      {
        "name": "nombre",
        "label": "Escenario",
        "type": "E",
        "options": [
          "base",
          "pesimista",
          "optimista"
        ]
      },
      {
        "name": "valorEmpresa",
        "label": "Valor de empresa",
        "type": "M"
      },
      {
        "name": "valorPatrimonio",
        "label": "Valor del patrimonio",
        "type": "M"
      }
    ]
  },
  {
    "name": "EmpresaComparable",
    "plural": "comparables",
    "label": "Comparable",
    "parent": "Valoracion",
    "module": "valoracion",
    "title": "empresa",
    "children": [],
    "fields": [
      {
        "name": "empresa",
        "label": "Empresa (universo de 85)",
        "type": "S"
      },
      {
        "name": "ticker",
        "label": "Ticker",
        "type": "S"
      },
      {
        "name": "logo",
        "label": "Logo",
        "type": "IMG"
      },
      {
        "name": "evEbitda",
        "label": "EV/EBITDA",
        "type": "N"
      }
    ]
  },
  {
    "name": "Contraparte",
    "plural": "contrapartes",
    "label": "Contraparte",
    "parent": "Mandato",
    "module": "contrapartes",
    "title": "nombre",
    "children": [
      "Interaccion"
    ],
    "fields": [
      {
        "name": "nombre",
        "label": "Nombre",
        "type": "S"
      },
      {
        "name": "logo",
        "label": "Logo",
        "type": "IMG"
      },
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "estratégico",
          "fondo de capital privado"
        ]
      },
      {
        "name": "pais",
        "label": "País",
        "type": "E",
        "options": [
          "Colombia",
          "México",
          "Perú",
          "Chile",
          "Estados Unidos",
          "España"
        ]
      },
      {
        "name": "prioridad",
        "label": "Prioridad",
        "type": "E",
        "options": [
          "alta",
          "media",
          "baja"
        ]
      }
    ]
  },
  {
    "name": "Interaccion",
    "plural": "interacciones",
    "label": "Interacción",
    "parent": "Contraparte",
    "module": "contrapartes",
    "title": "tipo",
    "children": [],
    "fields": [
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "teaser enviado",
          "NDA firmado",
          "IOI",
          "acceso al data room",
          "LOI"
        ]
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "precioMin",
        "label": "Precio mínimo",
        "type": "M"
      },
      {
        "name": "precioMax",
        "label": "Precio máximo",
        "type": "M"
      },
      {
        "name": "condiciones",
        "label": "Condiciones",
        "type": "T"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "vigente",
          "aceptada",
          "rechazada",
          "retirada"
        ]
      },
      {
        "name": "aprobadaComite",
        "label": "Aprobada por el comité",
        "type": "B"
      }
    ]
  },
  {
    "name": "Carpeta",
    "plural": "carpetas",
    "label": "Carpeta",
    "parent": "Mandato",
    "module": "dataroom",
    "title": "nombre",
    "children": [
      "Documento"
    ],
    "fields": [
      {
        "name": "nombre",
        "label": "Carpeta",
        "type": "E",
        "options": [
          "finanzas",
          "legal",
          "comercial",
          "RR. HH."
        ]
      },
      {
        "name": "icono",
        "label": "Ícono",
        "type": "IMG"
      },
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "S"
      }
    ]
  },
  {
    "name": "Documento",
    "plural": "documentos",
    "label": "Documento",
    "parent": "Carpeta",
    "module": "dataroom",
    "title": "nombre",
    "children": [
      "AccesoDocumento"
    ],
    "fields": [
      {
        "name": "nombre",
        "label": "Nombre",
        "type": "S"
      },
      {
        "name": "numeroVersion",
        "label": "Versión",
        "type": "I"
      },
      {
        "name": "url",
        "label": "URL",
        "type": "S"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "nivel",
        "label": "Nivel",
        "type": "E",
        "options": [
          "general",
          "restringido"
        ]
      }
    ]
  },
  {
    "name": "AccesoDocumento",
    "plural": "accesos",
    "label": "Acceso",
    "parent": "Documento",
    "module": "dataroom",
    "title": "contraparte",
    "children": [],
    "fields": [
      {
        "name": "contraparte",
        "label": "Contraparte",
        "type": "S"
      },
      {
        "name": "fecha",
        "label": "Fecha y hora",
        "type": "TS"
      },
      {
        "name": "accion",
        "label": "Acción",
        "type": "E",
        "options": [
          "apertura",
          "descarga"
        ]
      },
      {
        "name": "segundos",
        "label": "Tiempo (segundos)",
        "type": "I"
      },
      {
        "name": "marcaAgua",
        "label": "Marca de agua",
        "type": "S"
      }
    ]
  },
  {
    "name": "Banquero",
    "plural": "banqueros",
    "label": "Banquero",
    "parent": null,
    "module": "equipo",
    "title": "nombre",
    "children": [
      "Asignacion"
    ],
    "fields": [
      {
        "name": "nombre",
        "label": "Nombre",
        "type": "S"
      },
      {
        "name": "foto",
        "label": "Foto",
        "type": "IMG"
      },
      {
        "name": "cargo",
        "label": "Cargo",
        "type": "E",
        "options": [
          "analista",
          "asociado",
          "VP",
          "director",
          "socio"
        ]
      },
      {
        "name": "especialidad",
        "label": "Especialidad sectorial",
        "type": "S"
      },
      {
        "name": "tarifaHora",
        "label": "Costo por hora",
        "type": "M"
      }
    ]
  },
  {
    "name": "Asignacion",
    "plural": "asignaciones",
    "label": "Asignación",
    "parent": "Banquero",
    "module": "equipo",
    "title": "mandato",
    "children": [
      "RegistroHoras"
    ],
    "fields": [
      {
        "name": "mandato",
        "label": "Mandato (nombre clave)",
        "type": "S"
      },
      {
        "name": "rol",
        "label": "Rol",
        "type": "S"
      },
      {
        "name": "horasPresupuestadas",
        "label": "Horas presupuestadas",
        "type": "I"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "activa",
          "cerrada"
        ]
      },
      {
        "name": "alerta",
        "label": "Alerta al socio",
        "type": "B"
      }
    ]
  },
  {
    "name": "RegistroHoras",
    "plural": "registros-horas",
    "label": "Registro de horas",
    "parent": "Asignacion",
    "module": "equipo",
    "title": "fecha",
    "children": [],
    "fields": [
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "horas",
        "label": "Horas",
        "type": "N"
      },
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "S"
      }
    ]
  }
];

export const KPIS: Kpi[] = [
  {
    "label": "Mandatos",
    "entity": "Mandato",
    "agg": "count"
  },
  {
    "label": "Valor de empresa en mandatos",
    "entity": "Mandato",
    "field": "valorEmpresaEsperado",
    "agg": "sum",
    "money": true
  },
  {
    "label": "Contrapartes",
    "entity": "Contraparte",
    "agg": "count"
  },
  {
    "label": "Accesos al data room",
    "entity": "AccesoDocumento",
    "agg": "count"
  }
];
