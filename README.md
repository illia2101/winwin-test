
# WinWin Travel — Backend Test Task

## About the project

This project is a backend application built with Spring Boot. It consists of two independent services that communicate with each other.

The Auth API handles user registration, login, and authentication. The Data API is responsible for processing text and returning the result. PostgreSQL is used to store user information and processing history.

I built this project to practise working with microservices, JWT authentication, databases, and Docker.

## Technologies

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT
- Maven
- Docker
- Docker Compose
- Flyway

## Project structure

The project consists of three main parts:

- **Auth API** — handles user registration, login, JWT authentication, and communication with the Data API.
- **Data API** — processes text by converting it to uppercase and reversing it. It also validates an internal token.
- **PostgreSQL** — stores user accounts and text processing history.

## How it works

When a user sends a request to the Auth API, the service first checks their JWT token.

If the user is authenticated, the Auth API forwards the text to the Data API using an internal HTTP request.

The Data API checks the internal token, processes the text, and returns the result.

After receiving the response, the Auth API saves the original text and processed result in PostgreSQL and returns the result to the user.

## Running the project

Make sure Docker Desktop is running.

### 1. Clone the repository

```bash
git clone https://github.com/illia2101/winwin-test.git
cd winwin-test
```

### 2. Configure environment variables

Create a `.env` file in the project root.

Add the following variables:

```env
JWT_SECRET=your_base64_encoded_secret
INTERNAL_TOKEN=your_internal_token
```

The JWT secret must be Base64-encoded and contain at least 32 random bytes.

Use the same internal token for both services.

### 3. Start the application

Run:

```bash
docker compose up --build -d
```

This starts all three containers:

- PostgreSQL
- Auth API
- Data API

### 4. Check container status

```bash
docker compose ps
```

### 5. Stop the application

```bash
docker compose down
```

## API endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Log in and receive a JWT token |

### Text processing

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/process` | Process text (requires JWT authentication) |

### Example: Registration

Request:

```http
POST /api/auth/register
Content-Type: application/json
```

```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "password123"
}
```

### Example: Login

Request:

```http
POST /api/auth/login
Content-Type: application/json
```

```json
{
  "email": "test@example.com",
  "password": "password123"
}
```

The response contains a JWT token.

### Example: Text processing

Request:

```http
POST /api/process
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json
```

```json
{
  "text": "Hello World"
}
```

Response:

```json
{
  "result": "DLROW OLLEH"
}
```

## Internal service communication

The Auth API communicates with the Data API through HTTP requests inside the Docker network.

The Data API requires an `X-Internal-Token` header. Requests with a missing or invalid token are rejected with HTTP 403.

## Database

The application uses PostgreSQL with two main tables:

- **users** — stores user information, email, username, and hashed passwords.
- **processing_log** — stores the original text, processed result, associated user ID, and creation timestamp.

Each user can have multiple processing records.

## Security

- Passwords are hashed using BCrypt.
- JWT is used to authenticate users.
- Protected endpoints require a valid JWT token.
- Communication with the Data API is protected using an internal token.
- Environment variables are used to store application secrets.
