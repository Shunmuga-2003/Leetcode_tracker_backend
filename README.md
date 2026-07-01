# CodeArena

A full-stack coding contest and assessment platform — write code in an in-browser IDE, run it against real test cases, get instant AI-powered code review, and compete on a live leaderboard.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-61DAFB?style=flat&logo=react&logoColor=black)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white)
![Redux](https://img.shields.io/badge/Redux%20Toolkit-764ABC?style=flat&logo=redux&logoColor=white)

## Overview

CodeArena is a LeetCode-style platform built to simulate real coding contests end-to-end — from writing and executing code, to getting AI feedback on it, to seeing exactly where you rank against other participants.

## Features

- 🖊️ **In-browser code editor** — Monaco Editor with syntax highlighting across multiple languages (Java, Python, JavaScript, C++)
- ⚡ **Real-time code execution** — submissions run against test cases via the Piston API
- 🤖 **AI mentor** — Groq LLM (via LangChain4j) reviews submitted code and gives optimization hints and feedback
- 🔐 **Secure authentication** — JWT-based auth with Spring Security, role-based access control
- 🏆 **Live leaderboard** — contest-wise rankings based on problems solved, score, and time
- 📊 **User dashboard** — track solved problems, rating, and contest history
- 📄 **API documentation** — Swagger/OpenAPI integrated for exploring backend endpoints

## Tech Stack

**Backend**
- Java, Spring Boot, Spring Security
- MySQL + Spring Data JPA / Hibernate
- JWT for stateless authentication
- LangChain4j + Groq API for AI code review
- Piston API for sandboxed code execution
- Swagger / OpenAPI for API docs

**Frontend**
- React + Vite
- Redux Toolkit for state management
- Tailwind CSS
- Monaco Editor
- Axios (with JWT interceptors)
- React Router

## Architecture

```
┌─────────────┐        ┌──────────────────┐        ┌─────────────┐
│   React     │  HTTP  │   Spring Boot     │        │   MySQL     │
│   Frontend  │◄──────►│   Backend (JWT)   │◄──────►│   Database  │
└─────────────┘        └──────────────────┘        └─────────────┘
                               │
                    ┌──────────┴──────────┐
                    │                     │
              ┌─────▼─────┐       ┌───────▼──────┐
              │ Piston API │       │  Groq API     │
              │ (execution)│       │ (AI mentor)   │
              └────────────┘       └───────────────┘
```

## Getting Started

### Prerequisites
- Java 17+
- Node.js 18+
- MySQL 8+
- Maven

### Backend Setup

```bash
git clone https://github.com/Shunmuga-2003/codearena-backend.git
cd codearena-backend
```

Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/codearena
spring.datasource.username=root
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update

application.security.jwt.secret-key=your_jwt_secret
groq.api.key=your_groq_api_key
piston.api.url=https://emkc.org/api/v2/piston/execute
```

Run the server:
```bash
mvn spring-boot:run
```
Backend runs on `http://localhost:8080`. Swagger docs available at `/swagger-ui.html`.

### Frontend Setup

```bash
git clone https://github.com/Shunmuga-2003/codearena-frontend.git
cd codearena-frontend
npm install
cp .env.example .env   # set VITE_API_BASE_URL=http://localhost:8080/api
npm run dev
```
Frontend runs on `http://localhost:5173`.

## API Overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/signup` | Register a new user |
| POST | `/api/auth/login` | Authenticate and receive JWT |
| GET | `/api/contests` | List all contests |
| GET | `/api/contests/{id}` | Get contest details + problems |
| POST | `/api/submissions/run` | Run code against sample test cases |
| POST | `/api/submissions/submit` | Submit code for final evaluation |
| POST | `/api/ai-mentor/review` | Get AI-generated code review |
| GET | `/api/contests/{id}/leaderboard` | Get contest leaderboard |

Full interactive API docs available via Swagger at `/swagger-ui.html` once the backend is running.

## Roadmap

- [ ] Admin panel for contest/problem creation
- [ ] Test coverage (JUnit + React Testing Library)
- [ ] Docker Compose setup for one-command local deployment

## Author

**Shunmuga Sundaram P**
[GitHub](https://github.com/Shunmuga-2003) · [LeetCode](#) · [LinkedIn](#)

## License

This project is open source and available under the [MIT License](LICENSE).
