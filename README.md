# REST API Test Project (Spring Boot)

This project is a small, production-structured Spring Boot application intended for testing REST APIs locally and with Postman. It provides a simple Employee CRUD API backed by an in-memory repository. Use this as a starting point to push to GitHub and extend.

## What is included

- Maven-based Spring Boot application (Java 17)
- CRUD REST endpoints for `Employee` at `/api/employees`
- Input validation and global exception handling
- In-memory repository (suitable for tests and demos)
- Integration tests using Spring Boot Test and MockMvc
- Postman collection for quick testing: `postman/RestAPIs.postman_collection.json`

## Project structure (important files)

- `pom.xml` — Maven build file and dependencies
- `src/main/java/com/example/resttest` — application source
  - `controller/EmployeeController.java`
  - `service/EmployeeService.java`
  - `repository/InMemoryEmployeeRepository.java` (implementation)
  - `model/Employee.java`
  - `exception/GlobalExceptionHandler.java` and `NotFoundException.java`
- `src/test/java/...` — integration tests using MockMvc
- `postman/RestAPIs.postman_collection.json` — Postman collection

## How to run locally

1. Build the project and run tests:

```powershell
mvn clean package
```

2. Run the application:

```powershell
mvn spring-boot:run
```

The API will be available at `http://localhost:8080/api/employees`.

## API endpoints

- GET /api/employees — list all employees
- GET /api/employees/{id} — get single employee
- POST /api/employees — create employee (JSON body: name, role, email)
- PUT /api/employees/{id} — update employee
- DELETE /api/employees/{id} — delete employee

Validation errors return 400 with a JSON map of field -> message. A missing resource returns 404 with `{ "error": "employee_not_found" }`.

## Testing with Postman

1. Open Postman.
2. Import the collection file `postman/RestAPIs.postman_collection.json`.
3. Start the app (`mvn spring-boot:run`) and run the `Create Employee` request. It will return `201 Created` and a `Location` header pointing to the new resource.
4. Use `List Employees` to confirm.

## Pushing to GitHub

1. Initialize a repo in the project root (if not already):

```powershell
git init
git add .
git commit -m "Initial Spring Boot REST API project"
```

2. Create a repo on GitHub and follow the provided remote commands, e.g.: 

```powershell
git remote add origin https://github.com/<your-user>/<repo>.git
git branch -M main
git push -u origin main
```

## Notes & next steps

- This project uses an in-memory repository suitable for testing. For production, replace it with a JPA repository and a real database.
- Add more tests (edge cases, validation failures, concurrency) and CI (GitHub Actions) before deploying.

If you want, I can also:
- add a Dockerfile
- convert the repository to JPA with H2 or PostgreSQL
- add GitHub Actions for build/test

Happy to make any of those changes next.
