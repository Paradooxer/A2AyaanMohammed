// Student Name: Ayaan Mohammed
// Student ID: 991720524
package com.example.a2ayaanmohammed.service;

import com.example.a2ayaanmohammed.model.Movie;
import com.example.a2ayaanmohammed.repo.movieRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final movieRepo repo;
    public MovieService(movieRepo repo) {
        this.repo = repo;
    }
    public List<Movie> getAllMovies(){
        return repo.findAll();
    }
    public Movie getMovieById(int id){
        return repo.findById(id).orElse(null);
    }
    public Movie saveMovie(Movie movie){
        return repo.save(movie);
    }
    public void deleteMovie(int id){
        repo.deleteById(id);
    }

    public List<Movie> searchMovie(String searchType, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllMovies();
        }
        if ("genre".equalsIgnoreCase(searchType)) {
            return repo.findByGenreContainingIgnoreCase(keyword);
        }
        else {
            return repo.findByTitleContainingIgnoreCase(keyword);
        }
    }
}
