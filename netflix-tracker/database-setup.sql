-- Create database
CREATE DATABASE netflix_tracker;

-- Use the database
\c netflix_tracker;

-- Create tables (Spring Boot will auto-create these, but here's the manual SQL)
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    subscription_type VARCHAR(30),
    join_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movies (
    movie_id SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    genre VARCHAR(50),
    release_year INTEGER,
    duration INTEGER,
    rating_avg FLOAT DEFAULT 0.0,
    content_type VARCHAR(30),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE watch_history (
    watch_id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(user_id),
    movie_id INTEGER REFERENCES movies(movie_id),
    watch_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    rating INTEGER CHECK (rating >= 1 AND rating <= 5)
);

CREATE TABLE recommendations (
    rec_id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(user_id),
    movie_id INTEGER REFERENCES movies(movie_id),
    reason VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for better performance
CREATE INDEX idx_watch_history_user_id ON watch_history(user_id);
CREATE INDEX idx_watch_history_movie_id ON watch_history(movie_id);
CREATE INDEX idx_recommendations_user_id ON recommendations(user_id);

-- Sample data
INSERT INTO users (name, email, subscription_type) VALUES
('John Doe', 'john@example.com', 'Premium'),
('Jane Smith', 'jane@example.com', 'Basic'),
('Mike Johnson', 'mike@example.com', 'Premium');

INSERT INTO movies (title, genre, release_year, duration, content_type) VALUES
('The Matrix', 'Sci-Fi', 1999, 136, 'Movie'),
('Inception', 'Sci-Fi', 2010, 148, 'Movie'),
('The Dark Knight', 'Action', 2008, 152, 'Movie'),
('Pulp Fiction', 'Crime', 1994, 154, 'Movie'),
('Stranger Things', 'Sci-Fi', 2016, 50, 'Series');

INSERT INTO watch_history (user_id, movie_id, rating) VALUES
(1, 1, 5),
(1, 2, 4),
(2, 1, 4),
(2, 3, 5),
(3, 2, 3),
(3, 4, 5);