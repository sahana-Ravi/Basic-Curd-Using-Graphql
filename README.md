# GraphQL Employee Management API

A simple **CRUD API** built with **Spring Boot** and **GraphQL** to demonstrate how GraphQL works with relational data. The project manages **Employees** and **Departments** using an in-memory **H2 Database** and exposes GraphQL queries and mutations for data operations.

---

## ✨ Features

- Create, Read, Update and Delete Employees
- Create Departments
- Retrieve all employees
- Retrieve a single employee by ID
- Retrieve employees belonging to a specific department
- Retrieve all departments
- Employee ↔ Department relationship
- In-memory H2 Database
- GraphQL Playground support

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring for GraphQL
- Spring Data JPA
- H2 Database
- Lombok

---

## 📦 Dependencies

- Spring Boot Starter Web
- Spring Boot Starter GraphQL
- Spring Data JPA
- H2 Database
- Lombok
- Spring Boot Test
- Spring GraphQL Test

---

## 📂 Data Model

### Department

| Field | Type |
|-------|------|
| id | ID |
| name | String |

### Employee

| Field | Type |
|-------|------|
| id | ID |
| name | String |
| salary | Float |
| department | Department |

---

## 📜 GraphQL Schema

### Queries

- `getEmployees`
- `getEmployee(id)`
- `getEmployeesByDepartment(departmentId)`
- `getDepartments`

### Mutations

- `createEmployee(input)`
- `updateEmployee(id, input)`
- `deleteEmployee(id)`
- `createDepartment(input)`

---

## ▶️ Running the Project

1. Clone the repository

```bash
git clone https://github.com/your-username/graphql-employee-api.git
```

2. Navigate to the project

```bash
cd graphql-employee-api
```

3. Run the application

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

## 🌐 Endpoints

| Service | URL |
|----------|-----|
| GraphQL Endpoint | `http://localhost:8080/graphql` |
| H2 Console | `http://localhost:8080/h2-console` |

---

## 💡 Sample Query

```graphql
query {
  getEmployees {
    id
    name
    salary
    department {
      id
      name
    }
  }
}
```

### Sample Mutation

```graphql
mutation {
  createEmployee(
    input: {
      name: "Alice"
      salary: 65000
      departmentId: 1
    }
  ) {
    id
    name
    salary
  }
}
```

---

## 📚 Learning Objectives

This project demonstrates:

- GraphQL Queries
- GraphQL Mutations
- Schema Definition Language (SDL)
- Resolver implementation
- Entity relationships with JPA
- Spring Boot + GraphQL integration
- CRUD operations using GraphQL

---
## Postman Link
https://planetary-firefly-508379.postman.co/workspace/My-Workspace~98626206-4dd3-4cfa-8da2-8afe4becc025/collection/6a5907469dd7b62e3cce6885?action=share&creator=26153035
