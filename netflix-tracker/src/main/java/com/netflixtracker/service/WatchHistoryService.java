package com.netflixtracker.service;

import com.netflixtracker.dto.WatchHistoryDto;
import com.netflixtracker.model.Movie;
import com.netflixtracker.model.User;
import com.netflixtracker.model.WatchHistory;
import com.netflixtracker.repository.MovieRepository;
import com.netflixtracker.repository.UserRepository;
import com.netflixtracker.repository.WatchHistoryRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WatchHistoryService {
    private final WatchHistoryRepository watchHistoryRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final MovieService movieService;

    public WatchHistoryService(WatchHistoryRepository watchHistoryRepository, UserRepository userRepository, MovieRepository movieRepository, MovieService movieService) {
        this.watchHistoryRepository = watchHistoryRepository;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
        this.movieService = movieService;
    }

    public WatchHistory addWatchRecord(WatchHistoryDto watchHistoryDto) {
        User user = userRepository.findById(watchHistoryDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Movie movie = movieRepository.findById(watchHistoryDto.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        WatchHistory watchHistory = new WatchHistory();
        watchHistory.setUser(user);
        watchHistory.setMovie(movie);
        watchHistory.setRating(watchHistoryDto.getRating());

        WatchHistory saved = watchHistoryRepository.save(watchHistory);
        
        // Update movie average rating
        movieService.updateMovieRating(movie.getMovieId());
        
        return saved;
    }

    public List<WatchHistory> getWatchHistoryByUser(Long userId) {
        return watchHistoryRepository.findByUserUserId(userId);
    }

    public List<WatchHistory> getWatchHistoryByMovie(Long movieId) {
        return watchHistoryRepository.findByMovieMovieId(movieId);
    }

    public List<WatchHistory> getAllWatchHistory() {
        return watchHistoryRepository.findAll();
    }
}