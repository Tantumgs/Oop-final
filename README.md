# Gaming Tournament Manager

## Project Description
A Spring Boot 3.5 application for managing gaming tournaments, teams, and players. It allows creating tournaments, organizing matches, and calculating scores using different strategies.

## Technologies
- **Java 17+**
- **Spring Boot 3.5**
- **PostgreSQL**
- **JPA / Hibernate**
- **Lombok**
- **Gradle**

## Project Structure
- `controller/`: REST endpoints
- `service/`: Business logic (Interfaces and Implementations)
- `repository/`: Data access layer (JPA)
- `entity/`: Database models
- `dto/`: Data Transfer Objects for API requests/responses
- `pattern/`: Implementation of design patterns
- `exception/`: Global error handling

## Design Patterns Used
1. **Factory Method**: `TournamentFactory` is used to create tournament instances, decoupling the creation logic from the services.
2. **Strategy**: `ScoringStrategy` interface with `RegularTournamentScoring` and `RankedTournamentScoring` implementations allows changing point calculation logic at runtime.
3. **Observer**: Uses Spring's `ApplicationEventPublisher` and `@EventListener` to notify `NotificationListener` when a new tournament is created.

## Installation and Setup
1. Clone the repository.
2. Ensure PostgreSQL is running and create a database named `tournament_db`.
3. Configure `src/main/resources/application.properties` with your PostgreSQL credentials.
4. Run the application: `./gradlew bootRun`.

## API Endpoints
- **Players**: `GET /api/players`, `POST /api/players`
- **Teams**: `GET /api/teams`, `POST /api/teams`
- **Tournaments**: `GET /api/tournaments`, `POST /api/tournaments`
- **Matches**: 
  - `POST /api/matches` - Create a match
  - `POST /api/matches/{id}/process?strategy=regularScoring` - Process match result using Strategy pattern

## AI Use Statement
This project was developed with the assistance of AI (Gemini Code) to generate boilerplate code, DTOs, and implement design patterns according to OOP best practices.
