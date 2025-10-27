package com.netflixtracker.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "watch_history")
public class WatchHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "watch_id")
    private Long watchId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @Column(name = "watch_date")
    private LocalDateTime watchDate;

    @Column(name = "rating")
    private Integer rating;

    public WatchHistory() {}

    public Long getWatchId() { return watchId; }
    public void setWatchId(Long watchId) { this.watchId = watchId; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public LocalDateTime getWatchDate() { return watchDate; }
    public void setWatchDate(LocalDateTime watchDate) { this.watchDate = watchDate; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    @PrePersist
    protected void onCreate() {
        watchDate = LocalDateTime.now();
    }
}