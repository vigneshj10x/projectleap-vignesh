package com.netflixtracker.controller;

import com.netflixtracker.dto.WatchHistoryDto;
import com.netflixtracker.model.WatchHistory;
import com.netflixtracker.service.WatchHistoryService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/history")
public class WatchHistoryController {
    private final WatchHistoryService watchHistoryService;

    public WatchHistoryController(WatchHistoryService watchHistoryService) {
        this.watchHistoryService = watchHistoryService;
    }

    @PostMapping
    public ResponseEntity<WatchHistory> addWatchRecord(@RequestBody WatchHistoryDto watchHistoryDto) {
        try {
            WatchHistory watchHistory = watchHistoryService.addWatchRecord(watchHistoryDto);
            return new ResponseEntity<>(watchHistory, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WatchHistory>> getWatchHistoryByUser(@PathVariable Long userId) {
        List<WatchHistory> history = watchHistoryService.getWatchHistoryByUser(userId);
        return new ResponseEntity<>(history, HttpStatus.OK);
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<WatchHistory>> getWatchHistoryByMovie(@PathVariable Long movieId) {
        List<WatchHistory> history = watchHistoryService.getWatchHistoryByMovie(movieId);
        return new ResponseEntity<>(history, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<WatchHistory>> getAllWatchHistory() {
        List<WatchHistory> history = watchHistoryService.getAllWatchHistory();
        return new ResponseEntity<>(history, HttpStatus.OK);
    }
}