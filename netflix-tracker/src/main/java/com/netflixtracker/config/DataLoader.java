package com.netflixtracker.config;

import com.netflixtracker.model.Movie;
import com.netflixtracker.model.User;
import com.netflixtracker.model.WatchHistory;
import com.netflixtracker.repository.MovieRepository;
import com.netflixtracker.repository.UserRepository;
import com.netflixtracker.repository.WatchHistoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final WatchHistoryRepository watchHistoryRepository;

    public DataLoader(UserRepository userRepository, MovieRepository movieRepository, WatchHistoryRepository watchHistoryRepository) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
        this.watchHistoryRepository = watchHistoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create users
        User user1 = new User();
        user1.setName("John Doe");
        user1.setEmail("john@example.com");
        user1.setSubscriptionType("Premium");
        userRepository.save(user1);

        User user2 = new User();
        user2.setName("Jane Smith");
        user2.setEmail("jane@example.com");
        user2.setSubscriptionType("Basic");
        userRepository.save(user2);

        // Create movies
        Movie movie1 = new Movie();
        movie1.setTitle("The Matrix");
        movie1.setGenre("Sci-Fi");
        movie1.setReleaseYear(1999);
        movie1.setDuration(136);
        movie1.setContentType("Movie");
        movie1.setRatingAvg(4.5f);
        movie1.setImageUrl("/images/matrix.jpg");
        movieRepository.save(movie1);

        Movie movie2 = new Movie();
        movie2.setTitle("Inception");
        movie2.setGenre("Sci-Fi");
        movie2.setReleaseYear(2010);
        movie2.setDuration(148);
        movie2.setContentType("Movie");
        movie2.setRatingAvg(4.2f);
        movie2.setImageUrl("/images/inception.jpg");
        movieRepository.save(movie2);

        // Create watch history
        WatchHistory watch1 = new WatchHistory();
        watch1.setUser(user1);
        watch1.setMovie(movie1);
        watch1.setRating(5);
        watchHistoryRepository.save(watch1);

        WatchHistory watch2 = new WatchHistory();
        watch2.setUser(user2);
        watch2.setMovie(movie2);
        watch2.setRating(4);
        watchHistoryRepository.save(watch2);
    }
}