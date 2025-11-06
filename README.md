# Employee API

Simple Spring Boot REST API to manage employee records (H2 DB).

## Run
- Java 17+, Maven installed
- From project root:
  - mvn clean package
  - mvn spring-boot:run  (or run EmployeeApplication)

## H2 console
- http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb, username sa, password empty

## Endpoints
- POST /api/employees : create (JSON body: name, email, lastName?, phone?, address?)
- GET /api/employees/email/{email} : get by email (repo)
- GET /api/employees/email/spec/{email} : get by email (JPA Specification)
- GET /api/employees/email/hql/{email} : get by email (JPQL)
- GET /api/employees/email/native/{email} : get by email (native SQL)
- GET /api/employees/name/{name} : get by name (repo) — name may not be unique
- PUT /api/employees/details/{email} : update lastName/phone/address
- PATCH /api/employees/phone/{email} : update phone only (JSON body: {"phone":"123"})
- DELETE /api/employees/{email} : delete by email