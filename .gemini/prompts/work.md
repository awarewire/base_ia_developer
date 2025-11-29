# Work Context for Agents

## Backend (Spring Boot MVC)
- Root: `/aware-books`
- Packages of interest:
  - Controllers: `/src/main/java/com/awarewire/controller/**`
  - Services: `/src/main/java/com/awarewire/service/**` and `/src/main/java/com/awarewire/service/impl/**`
  - Repositories: `/src/main/java/com/awarewire/repo/**`
  - Models (JPA entities): `/src/main/java/com/awarewire/model/**`
- Tech:
  - Spring Boot 3 (MVC)
  - Spring Data JPA
  - PostgreSQL (via `docker-compose.yml`)
- There is **no OpenAPI/Swagger**. Endpoints must be derived from controller annotations (`@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`), method signatures, and DTOs/entities.

**Resources:**
- `Book`, `Category`, `Client`, `Sale`
  - Typical fields: IDs (UUID or Long), names, prices, relations (`@ManyToOne`, `@OneToMany`).

## Frontend (Angular 20 Target)
- Target folder: `../aware-books-ui/` (created outside backend).


## Environment:
export const environment = { apiUrl: 'http://localhost:8080' };