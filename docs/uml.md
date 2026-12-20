# Diagrama de clases

```mermaid
classDiagram
  class Cliente {
    String razonSocial
    String nit
    String logo
    String sector
    String pais
    BigDecimal ingresosAnuales
    String contacto
    Boolean coincidenciasResueltas
  }
  class Mandato {
    String nombreClave
    String tipo
    LocalDate fechaFirma
    BigDecimal valorEmpresaEsperado
    BigDecimal retainerMensual
    BigDecimal porcentajeExito
    String estado
  }
  class Hito {
    String nombre
    LocalDate fechaObjetivo
    LocalDate fechaReal
    String responsable
  }
  class Valoracion {
    LocalDate fecha
    String metodologia
    Integer numeroVersion
    String analista
    BigDecimal ebitdaBase
    BigDecimal crecimiento
    BigDecimal wacc
    BigDecimal g
    BigDecimal multiplo
    Boolean publicada
    String revisadaPor
  }
  class Escenario {
    String nombre
    BigDecimal valorEmpresa
    BigDecimal valorPatrimonio
  }
  class EmpresaComparable {
    String empresa
    String ticker
    String logo
    BigDecimal evEbitda
  }
  class Contraparte {
    String nombre
    String logo
    String tipo
    String pais
    String prioridad
  }
  class Interaccion {
    String tipo
    LocalDate fecha
    BigDecimal precioMin
    BigDecimal precioMax
    String condiciones
    String estado
    Boolean aprobadaComite
  }
  class Carpeta {
    String nombre
    String icono
    String descripcion
  }
  class Documento {
    String nombre
    Integer numeroVersion
    String url
    LocalDate fecha
    String nivel
  }
  class AccesoDocumento {
    String contraparte
    LocalDateTime fecha
    String accion
    Integer segundos
    String marcaAgua
  }
  class Banquero {
    String nombre
    String foto
    String cargo
    String especialidad
    BigDecimal tarifaHora
  }
  class Asignacion {
    String mandato
    String rol
    Integer horasPresupuestadas
    String estado
    Boolean alerta
  }
  class RegistroHoras {
    LocalDate fecha
    BigDecimal horas
    String descripcion
  }
  Cliente "1" --> "*" Mandato
  Mandato "1" --> "*" Hito
  Mandato "1" --> "*" Valoracion
  Valoracion "1" --> "*" Escenario
  Valoracion "1" --> "*" EmpresaComparable
  Mandato "1" --> "*" Contraparte
  Contraparte "1" --> "*" Interaccion
  Mandato "1" --> "*" Carpeta
  Carpeta "1" --> "*" Documento
  Documento "1" --> "*" AccesoDocumento
  Banquero "1" --> "*" Asignacion
  Asignacion "1" --> "*" RegistroHoras
```
