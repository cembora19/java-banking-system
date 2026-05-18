# Java Banking System (Spring Boot)

> Archived learning project. The more complete continuation of this work is
> [FinCoreX](https://github.com/cembora19/FinCoreX).

A simple backend banking system built with:

- Spring Boot
- JDBC (PostgreSQL)
- REST API
- Global Exception Handling
- DTO-based architecture

---

## Features

- Create user
- Get user by id
- Delete user
- List users
- PostgreSQL integration
- Standard API response format

---

## API Structure

All responses follow:

```json
{
  "success": true,
  "data": {},
  "message": "..."
}
```

## Database configuration

The JDBC example reads its connection settings from environment variables:

```bash
export DB_URL='jdbc:postgresql://localhost:5432/appdb'
export DB_USER='postgres'
export DB_PASSWORD='replace-me'
```

Credentials are intentionally not stored in the repository.
