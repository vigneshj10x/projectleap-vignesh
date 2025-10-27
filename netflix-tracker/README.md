# Netflix-Style Movie Streaming Tracker

A Spring Boot web application that tracks user viewing behavior, movie ratings, and generates recommendations.

## Features

- User registration and management
- Movie catalog management
- Watch history tracking with ratings
- Analytics for top-watched and top-rated movies
- RESTful API endpoints

## Tech Stack

- **Backend**: Spring Boot (Spring Web, Spring Data JPA)
- **Database**: PostgreSQL
- **Build Tool**: Maven
- **Additional**: Lombok, Thymeleaf

## Project Structure

```
com.netflixtracker
├── controller/     # REST Controllers
├── service/        # Business Logic
├── repository/     # Data Access Layer
├── model/          # JPA Entities
├── dto/            # Data Transfer Objects
└── NetflixTrackerApplication.java
```

## Database Schema

### Tables
- **users**: User information and subscription details
- **movies**: Movie catalog with metadata
- **watch_history**: User viewing records and ratings
- **recommendations**: Personalized movie suggestions

## Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL 12+

### Database Setup
1. Install PostgreSQL
2. Create database: `CREATE DATABASE netflix_tracker;`
3. Update `application.yml` with your database credentials
4. Run the provided `database-setup.sql` script for sample data

### Running the Application
```bash
# Clone and navigate to project
cd netflix-tracker

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Users
- `POST /api/users` - Create new user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID

### Movies
- `POST /api/movies` - Add new movie
- `GET /api/movies` - Get all movies
- `GET /api/movies/{id}` - Get movie by ID
- `GET /api/movies/genre/{genre}` - Get movies by genre
- `GET /api/movies/top-rated` - Get top-rated movies
- `GET /api/movies/most-watched` - Get most-watched movies

### Watch History
- `POST /api/history` - Add watch record
- `GET /api/history/user/{id}` - Get user's watch history
- `GET /api/history/movie/{id}` - Get movie's watch history

## Sample API Requests

### Create User
```json
POST /api/users
{
    "name": "John Doe",
    "email": "john@example.com",
    "subscriptionType": "Premium"
}
```

### Add Movie
```json
POST /api/movies
{
    "title": "The Matrix",
    "genre": "Sci-Fi",
    "releaseYear": 1999,
    "duration": 136,
    "contentType": "Movie"
}
```

### Record Watch History
```json
POST /api/history
{
    "userId": 1,
    "movieId": 1,
    "rating": 5
}
```

## Testing

Run tests with:
```bash
mvn test
```

## Future Enhancements

- Spring Security authentication
- Recommendation engine based on viewing history
- Thymeleaf UI dashboard
- Advanced analytics and reporting
- User preferences and watchlists