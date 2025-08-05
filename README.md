# Employee Records App

This project contains:
- `react-frontend`: A React app (Vite, TypeScript) to display employee records.
- `springboot-backend`: A Spring Boot app (Gradle, Java) exposing a REST API to fetch employee records from an in-memory H2 database.

## How to Run

### Backend
1. Open a terminal in `springboot-backend`.
2. Run: `./gradlew bootRun` (or `gradlew.bat bootRun` on Windows)
3. The API will be available at `http://localhost:8080/api/employees`.

### Frontend
1. Open a terminal in `react-frontend`.
2. Run: `npm install` then `npm run dev`
3. The app will be available at `http://localhost:5173`.

## API Example
- `GET /api/employees` returns a list of employees.
