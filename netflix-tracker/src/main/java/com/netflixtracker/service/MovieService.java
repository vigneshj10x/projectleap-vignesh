package com.netflixtracker.service;

import com.netflixtracker.dto.MovieDto;
import com.netflixtracker.model.Movie;
import com.netflixtracker.repository.MovieRepository;
import com.netflixtracker.repository.WatchHistoryRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final WatchHistoryRepository watchHistoryRepository;

    public MovieService(MovieRepository movieRepository, WatchHistoryRepository watchHistoryRepository) {
        this.movieRepository = movieRepository;
        this.watchHistoryRepository = watchHistoryRepository;
    }

    public Movie createMovie(MovieDto movieDto) {
        Movie movie = new Movie();
        movie.setTitle(movieDto.getTitle());
        movie.setGenre(movieDto.getGenre());
        movie.setReleaseYear(movieDto.getReleaseYear());
        movie.setDuration(movieDto.getDuration());
        movie.setContentType(movieDto.getContentType());
        movie.setRatingAvg(0.0f);
        
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenre(genre);
    }

    public List<Movie> getTopRatedMovies() {
        return movieRepository.findTopRatedMovies();
    }

    public List<Movie> getMostWatchedMovies() {
        return movieRepository.findMostWatchedMovies();
    }

    public void updateMovieRating(Long movieId) {
        Double avgRating = watchHistoryRepository.findAverageRatingByMovieId(movieId);
        if (avgRating != null) {
            Movie movie = movieRepository.findById(movieId).orElse(null);
            if (movie != null) {
                movie.setRatingAvg(avgRating.floatValue());
                movieRepository.save(movie);
            }
        }
    }
}