# API REST

Base: `http://localhost:8080/api`. Errores en JSON: `{fecha, estado, codigo, mensaje}` (422 regla de negocio, 404 no encontrado, 409 versión o integridad).

| Recurso | Endpoints |
|---|---|
| `clientes` | `GET /clientes[?parentId=]`, `GET /clientes/{id}`, `GET /clientes/{id}/calc`, `GET /clientes/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `mandatos` | `GET /mandatos[?parentId=]`, `GET /mandatos/{id}`, `GET /mandatos/{id}/calc`, `GET /mandatos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `hitos` | `GET /hitos[?parentId=]`, `GET /hitos/{id}`, `GET /hitos/{id}/calc`, `GET /hitos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `valoraciones` | `GET /valoraciones[?parentId=]`, `GET /valoraciones/{id}`, `GET /valoraciones/{id}/calc`, `GET /valoraciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `escenarios` | `GET /escenarios[?parentId=]`, `GET /escenarios/{id}`, `GET /escenarios/{id}/calc`, `GET /escenarios/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `comparables` | `GET /comparables[?parentId=]`, `GET /comparables/{id}`, `GET /comparables/{id}/calc`, `GET /comparables/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `contrapartes` | `GET /contrapartes[?parentId=]`, `GET /contrapartes/{id}`, `GET /contrapartes/{id}/calc`, `GET /contrapartes/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `interacciones` | `GET /interacciones[?parentId=]`, `GET /interacciones/{id}`, `GET /interacciones/{id}/calc`, `GET /interacciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `carpetas` | `GET /carpetas[?parentId=]`, `GET /carpetas/{id}`, `GET /carpetas/{id}/calc`, `GET /carpetas/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `documentos` | `GET /documentos[?parentId=]`, `GET /documentos/{id}`, `GET /documentos/{id}/calc`, `GET /documentos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `accesos` | `GET /accesos[?parentId=]`, `GET /accesos/{id}`, `GET /accesos/{id}/calc`, `GET /accesos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `banqueros` | `GET /banqueros[?parentId=]`, `GET /banqueros/{id}`, `GET /banqueros/{id}/calc`, `GET /banqueros/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `asignaciones` | `GET /asignaciones[?parentId=]`, `GET /asignaciones/{id}`, `GET /asignaciones/{id}/calc`, `GET /asignaciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `registros-horas` | `GET /registros-horas[?parentId=]`, `GET /registros-horas/{id}`, `GET /registros-horas/{id}/calc`, `GET /registros-horas/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| externo | `GET /externo/sarlaft/{nit}`: restrictive lists (SARLAFT): matches for the company and its partners (simulado) |
| auditoría | `GET /auditoria`: últimas 100 operaciones |
