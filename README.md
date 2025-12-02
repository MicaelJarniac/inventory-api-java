# Inventory API (Spring Boot + OpenAPI)

A tiny, straight-forward REST API demonstrating CRUD operations for an **inventory system**, using:

- Spring Boot (Web + Validation)
- In-memory storage (no database)
- Swagger/OpenAPI via `springdoc-openapi` (Swagger UI included)

## Requirements

- Java 17+
- Maven 3.9+

## Run

```bash
mvn spring-boot:run
```

The app runs on: http://localhost:8080

## Swagger UI / OpenAPI

- Swagger UI: http://localhost:8080/swagger-ui
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## API Endpoints

Base path: `/api/items`

- `GET /api/items` — list items
- `GET /api/items/{id}` — get an item
- `POST /api/items` — create an item
- `PUT /api/items/{id}` — update (replace) an item
- `DELETE /api/items/{id}` — delete an item

### Example JSON (create/update)

```json
{
  "name": "Laptop Stand",
  "description": "Aluminum stand",
  "quantity": 10,
  "unitPrice": 129.90
}
```

## Notes

- Items are stored in a thread-safe `ConcurrentHashMap`.
- IDs are generated as UUID strings on create.
- There is a tiny startup seed for two sample items.
