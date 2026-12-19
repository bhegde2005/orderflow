# OrderFlow notes

## Sat 1 (2026-12-19): Order Service

Interview takeaway: persistence context, dirty checking, DTOs and @Version.

- Persistence context: the EntityManager's first-level cache for one transaction. Entities loaded or saved inside it are "managed"; after the transaction ends they are "detached".
- Dirty checking: at flush, Hibernate compares each managed entity with its loaded snapshot and issues UPDATEs for changes, so no explicit save() is needed.
- Why DTOs: entities never leave the service layer, so lazy collections cannot blow up in serialization and the API contract is independent of the schema.
- What @Version protects against: lost updates. Hibernate adds `WHERE version = ?`; a concurrent writer gets an OptimisticLockException instead of silently overwriting. Cost: callers must retry or return 409.
- N+1: loading a list and then lazily touching each order's items. Fixed with @EntityGraph("items") on the repository queries.
- open-in-view=false: no lazy loading in the web layer; loading is decided in the service.
- Errors: RFC 7807 ProblemDetail via ResponseEntityExceptionHandler, with a field-level `errors` array on 400.
- Schema: Flyway owns it, Hibernate only validates (ddl-auto=validate).