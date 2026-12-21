# EmployeePayroll-Spring-H2

Employee Payroll App using Java 21 and Spring Boot, built in layers:
controller, service, DTO and model. Data is stored in a list for now.

## Branches
- main: README only
- develop: all completed use cases
- feature/uc1-project-setup: Section 1 UC1, Spring project setup with H2
- feature/uc2-rest-controller: Section 1 UC2, REST controller for the HTTP methods
- feature/s2-uc1-dto-model: Section 2 UC1, DTO and Model
- feature/s2-uc2-service-layer: Section 2 UC2, Services Layer with @Autowired
- feature/s2-uc3-local-list: Section 2 UC3, store data in a list

## REST calls
- GET /employeepayrollservice/
- GET /employeepayrollservice/get/{id}
- POST /employeepayrollservice/create
- PUT /employeepayrollservice/update/{id}
- DELETE /employeepayrollservice/delete/{id}
