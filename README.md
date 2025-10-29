# Inventory Management (Simple Java Full-Stack)

This is a minimal Spring Boot full-stack example implementing Add/Update/Delete inventory operations with audit logs, using H2 in-memory DB and HTTP Basic auth for simplicity.

Run

1) Quick helper (downloads Maven and runs build) — Windows PowerShell

If you don't have Maven installed, run the included helper script which downloads a temporary Maven distribution and runs the build. This avoids installing Maven globally.

```powershell
# run from project root (PowerShell)
.\n+\build-and-run.ps1
```

2) If you already have Maven installed and on PATH:

```powershell
mvn -v
- POST /api/products       -> add product (body JSON)
mvn spring-boot:run
```

Open the app in a browser:
- Frontend (if provided): http://localhost:8080/
- H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb)

Default credentials (HTTP Basic):
- admin / password  (ROLE_ADMIN)
- user / password   (ROLE_USER)

API endpoints (JSON):
- GET  /api/products       -> list products
- POST /api/products       -> add product (body JSON)
- PUT  /api/products/{id}  -> update
- DELETE /api/products/{id} -> delete
- GET  /api/audit          -> list audit logs
- GET  /api/products/report/stock-summary -> simple stock summary

Notes
- The project was updated to compile with Java 21 by setting `<java.version>` to 21 and adding the maven compiler plugin with `<release>`.
- Validation annotations were added to `ProductDto` and a validation error handler was added to `GlobalExceptionHandler` to return field-level messages.
- The helper script `build-and-run.ps1` will download Maven into a temporary folder and run the build; it requires an internet connection.

For further assistance I can:
- Add a Maven wrapper into the repo (it includes binary wrapper files) so you can build without the helper script.
- Run the build here if you enable a Maven environment or allow me to add the wrapper files.
- PUT  /api/products/{id}  -> update
- DELETE /api/products/{id} -> delete (ADMIN only)
- GET  /api/audit          -> list audit logs

Notes
- This project is intentionally simple to be easy to read and extend. For production use, add proper authentication, pagination, validations, and external DB.
