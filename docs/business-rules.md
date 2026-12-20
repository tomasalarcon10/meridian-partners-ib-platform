# Reglas de negocio

| Código | Módulo | Entidad | Regla |
|---|---|---|---|
| B1 | Clientes y mandatos | Mandato | No se puede firmar un mandato con coincidencias SARLAFT sin resolver. |
| B2 | Clientes y mandatos | Contraparte | La firma no puede representar al vendedor y a un comprador en el mismo deal (conflicto de interés). |
| B3 | Valoración | Valoracion | Una valoración no puede publicarse al cliente sin revisión de un director. |
| B4 | Valoración | Valoracion | Un WACC menor o igual a g bloquea el cálculo del DCF. |
| B6 | Contrapartes | Interaccion | Una LOI por debajo del piso del rango de valoración no puede aceptarse sin aprobación del comité. |
| B5 | Data room | AccesoDocumento | Una contraparte sin NDA firmado no puede ver nada distinto al teaser. |
| B7 | Data room | AccesoDocumento | Un documento restringido solo lo ven contrapartes en etapa LOI. |
| B8 | Data room | AccesoDocumento | Todo documento descargado lleva una marca de agua con el nombre de quien lo descargó. |
| B9 | Equipo y rentabilidad | Asignacion | Un analista no puede tener más de cuatro mandatos activos. |
| B10 | Equipo y rentabilidad | RegistroHoras | Un mandato de consultoría que supere el 120 % de las horas presupuestadas genera alerta al socio. |

Cada regla vive en `backend/.../service/BusinessRules.java` y lanza `BusinessException` con su código; el mensaje en español sale de `messages_es.properties`.
