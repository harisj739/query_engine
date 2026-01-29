# Rule-Based Segmentation & Query Evaluation Engine

This project is a production-style demo of a rule-based segmentation engine. Segment definitions are expressed as JSON, compiled into an AST, optimized with rule-based rewrites, and evaluated against user data stored in PostgreSQL and in-memory.

## Architecture
Layered packages:

- `api` – REST controllers + request/response DTOs
- `parser` – JSON DSL parsing + semantic validation
- `ast` – query node definitions
- `optimizer` – rule-based query rewrites
- `planner` – logical execution plan + JPA specification builder
- `engine` – compilation + evaluation orchestration
- `storage` – Spring Data JPA repository
- `metrics` – lightweight observability
- `model` – domain entities
- `config` – application wiring

## Segment DSL
Example input:

```json
{
  "and": [
    { "field": "age", "op": ">", "value": 25 },
    { "field": "country", "op": "=", "value": "US" },
    {
      "or": [
        { "field": "score", "op": ">=", "value": 80 },
        { "field": "isActive", "op": "=", "value": true }
      ]
    }
  ]
}
```

Supported operators:
- Logical: `and`, `or`, `not`
- Comparison: `=`, `!=`, `>`, `<`, `>=`, `<=`

## Compilation & Optimization
Pipeline:

1. Parse JSON into an AST (`parser` + `ast`)
2. Validate semantics (unknown fields, type mismatches, invalid operators)
3. Rewrite and optimize the AST:
   - Flatten nested `AND/OR`
   - Remove redundant predicates
   - Constant folding
   - Short-circuit `true/false`
   - Simplify single-child `AND/OR`, double negation
4. Convert to a logical plan for in-memory evaluation and a JPA `Specification` for DB evaluation

These steps mirror real query engine phases: parsing, semantic analysis, logical rewriting, planning, and execution.

## API

### `POST /segments/evaluate`
Evaluates one or more segment definitions. Supports evaluation modes:
- `MEMORY`
- `DB`
- `BOTH` (default)

Request:
```json
{
  "mode": "BOTH",
  "segments": [
    { "field": "age", "op": ">", "value": 25 }
  ]
}
```

Response:
```json
{
  "results": [
    {
      "index": 0,
      "matchedUserIdsDb": [1, 4, 6],
      "matchedUserIdsMemory": [1, 4, 6],
      "compilationTimeMs": 0,
      "evaluationTimeDbMs": 3,
      "evaluationTimeMemoryMs": 0
    }
  ],
  "aggregateMetrics": {
    "compilationCount": 1,
    "evaluationCount": 2,
    "totalCompilationNanos": 320000,
    "totalEvaluationNanos": 5100000,
    "totalMatched": 6
  }
}
```

### `GET /metrics`
Returns aggregate metrics for all evaluations:
```json
{
  "compilationCount": 12,
  "evaluationCount": 20,
  "totalCompilationNanos": 2400000,
  "totalEvaluationNanos": 18000000,
  "totalMatched": 34
}
```

## Database
Schema:
```
users(id, age, country, score, is_active)
```

Seed data is provided in `src/main/resources/data.sql`.

## Running
1. Configure PostgreSQL in `src/main/resources/application.yml`
2. Start the service:
```
mvn spring-boot:run
```
3. Example request:
```
curl -X POST http://localhost:8080/segments/evaluate \
  -H "Content-Type: application/json" \
  -d '{"segments":[{"field":"age","op":">","value":25}]}'
```

## Tests
Unit tests cover parser, optimizer, and engine. Integration tests validate the API.

```
mvn test
```

## Notes on Query Engine Concepts
This system demonstrates:
- **Compilation**: JSON → AST → logical plan / Specification
- **Optimization**: Rule-based rewrites over AST
- **Evaluation**: In-memory execution and database-backed execution
- **Observability**: Compilation and evaluation timing, match counts
