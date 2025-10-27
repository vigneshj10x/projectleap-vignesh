# Netflix Tracker - Setup Instructions

## Prerequisites Installation

### 1. Install Java 17
- Download from: https://adoptium.net/temurin/releases/
- Add to PATH environment variable

### 2. Install Maven
- Download from: https://maven.apache.org/download.cgi
- Extract and add bin folder to PATH

### 3. Install PostgreSQL
- Download from: https://www.postgresql.org/download/
- Create database: `netflix_tracker`
- Default credentials: username=postgres, password=password

## Quick Start

### Option 1: Using Maven (Recommended)
```bash
# Navigate to project directory
cd netflix-tracker

# Run the application
mvn clean compile spring-boot:run
```

### Option 2: Using IDE
1. Open project in VS Code/IntelliJ
2. Install Java Extension Pack
3. Run NetflixTrackerApplication.java

### Option 3: Using Docker
```bash
# Build and run with Docker Compose
docker-compose up --build
```

## Access the Application

Once running, open your browser and go to:
- **Web Dashboard**: http://localhost:8080
- **API Endpoints**: http://localhost:8080/api/users, /api/movies, /api/history

## Sample API Testing

### Create User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@test.com","subscriptionType":"Premium"}'
```

### Add Movie
```bash
curl -X POST http://localhost:8080/api/movies \
  -H "Content-Type: application/json" \
  -d '{"title":"Avatar","genre":"Sci-Fi","releaseYear":2009,"duration":162,"contentType":"Movie"}'
```

### Record Watch
```bash
curl -X POST http://localhost:8080/api/history \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"movieId":1,"rating":5}'
```

## Troubleshooting

- **Port 8080 in use**: Change port in application.yml
- **Database connection failed**: Check PostgreSQL is running
- **Maven not found**: Add Maven to system PATH
- **Java version error**: Ensure Java 17+ is installed

## Features Available

✅ User Management
✅ Movie Catalog
✅ Watch History Tracking
✅ Rating System
✅ Analytics Dashboard
✅ REST API Endpoints
✅ Web Interface