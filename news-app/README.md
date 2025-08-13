# News App (Spring Boot) - Skeleton Project

This project is a skeleton implementation of a Spring Boot application that demonstrates:
- User registration & login (JWT)
- Preferences CRUD for logged-in user
- Fetching news from external APIs using WebClient
- In-memory H2 database

## How to run

1. Build with Maven:
   ```bash
   mvn clean package
   ```

2. Run:
   ```bash
   mvn spring-boot:run
   ```

3. H2 console: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:newsdb`

4. Replace `jwt.secret` and `newsapi.key` in `src/main/resources/application.properties` before running in production.

API endpoints:
- POST /api/register
- POST /api/login
- GET /api/preferences
- PUT /api/preferences
- GET /api/news
