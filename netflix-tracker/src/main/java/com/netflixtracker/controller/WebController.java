package com.netflixtracker.controller;

import com.netflixtracker.service.MovieService;
import com.netflixtracker.service.UserService;
import com.netflixtracker.service.WatchHistoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    private final UserService userService;
    private final MovieService movieService;
    private final WatchHistoryService watchHistoryService;

    public WebController(UserService userService, MovieService movieService, WatchHistoryService watchHistoryService) {
        this.userService = userService;
        this.movieService = movieService;
        this.watchHistoryService = watchHistoryService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalUsers", userService.getAllUsers().size());
        model.addAttribute("totalMovies", movieService.getAllMovies().size());
        model.addAttribute("totalWatchHistory", watchHistoryService.getAllWatchHistory().size());
        model.addAttribute("topRated", movieService.getTopRatedMovies());
        model.addAttribute("mostWatched", movieService.getMostWatchedMovies());
        return "dashboard";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @GetMapping("/movies")
    public String movies(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "movies";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("watchHistory", watchHistoryService.getAllWatchHistory());
        return "history";
    }
}