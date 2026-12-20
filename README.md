# Meridian Partners: an M&A and financial-advisory platform with a permissioned data room

Meridian Partners is a fictional investment-banking boutique (Bogotá and Mexico City, 30 bankers, 70+ closed deals) that ran its deals on email threads, Excel buyer lists and uncontrolled shared links until a teaser leaked to a competitor. The platform manages each mandate end to end: AML screening before signing (simulated SARLAFT), milestones, valuations (DCF and trading comparables drawn from my 85-company universe, with scenarios and a consolidated range), the buyer funnel from teaser to LOI, a virtual data room with stage-based permissions, an access log and watermarked downloads, and banker workload and mandate profitability.

![Home](docs/screenshots/home.png)

Demo video: `docs/demo.mp4`.

## What it does

5 modules, 14 entities, 10 business rules (B1-B10) and 7 entities with calculated values:

- **Clients and mandates**: Cliente, Mandato, Hito.
- **Valuation**: Valoracion, Escenario, EmpresaComparable.
- **Buyers and investors**: Contraparte, Interaccion.
- **Virtual data room**: Carpeta, Documento, AccesoDocumento.
- **Team and profitability**: Banquero, Asignacion, RegistroHoras.

Simulated external services (deterministic, so the project runs offline):

- `sarlaft`: Restrictive lists (SARLAFT): given a tax ID, returns matches on control lists.

Every record has a PDF sheet (OpenPDF), every change is written to an audit log, and every screen supports search and filters.

![List](docs/screenshots/list.png)

![Detail](docs/screenshots/detail.png)

## Architecture

```
frontend/  Angular 20, standalone components, Signals, httpResource + HttpClient, reactive forms,
           hash router with a 404 page, notice interceptor, Bootstrap 5 with custom styles
backend/   Java 21, Spring Boot 3.5, layered: Entity -> Repository -> Service (+ BusinessRules) -> DTO (ModelMapper) -> REST Controller
           JPA with H2 in development and a PostgreSQL profile, data.sql seed data in COP,
           Spanish error messages (messages_es.properties), OpenPDF reports
docs/      user stories, UML class diagram, business rules B1-B10, API reference, releases R1-R9, DAKI retrospective
postman/   API collection run by Newman in CI
```

Design decisions:

- **Money is `BigDecimal`**, never `double`, in entities, DTOs and rules.
- **Every write is `@Transactional`** and every entity has a `@Version` column (optimistic locking), so two users editing the same record get a clear 409 instead of a silent overwrite.
- **Business rules live in one place** (`BusinessRules.java`), each with a code that maps to a Spanish message, so the API, the tests and the wiki speak the same language.
- **The frontend is metadata-driven**: one list, detail and form component render every entity from `meta.ts`, so a new attribute is one line instead of a new screen.

## Quality

- JUnit: 8 tests (every endpoint, PDF and calculation; enumerated values; optimistic locking; business rules).
- Postman collection with tests, run by Newman in GitHub Actions.
- Vitest unit tests for the frontend logic and Playwright end-to-end tests on the demo build.
- GitHub Actions CI (`.github/workflows/ci.yml`) and a SonarQube configuration (`sonar-project.properties`).

## Run it

```bash
# backend (http://localhost:8080/api, H2 console at /h2-console)
cd backend && mvn spring-boot:run
# frontend (http://localhost:4200)
cd frontend && npm install && npm start
# frontend alone with the bundled seed data
cd frontend && npm run build:demo
```

## Development process and use of AI

I wrote the client brief (modules, entities, attributes, calculated values and business rules) and decided the architecture, applying what I learned in the Modern Software Engineering course (ISIS2211, Universidad de los Andes). I built the project with Claude (Anthropic) as a coding assistant: it helped me write a small generator that turns the specification into the layered Spring Boot code, the metadata-driven Angular screens, the seed data, the documentation and the tests, and helped write the business rules and this README. The rules, the tests and the screens were reviewed and run by me.
