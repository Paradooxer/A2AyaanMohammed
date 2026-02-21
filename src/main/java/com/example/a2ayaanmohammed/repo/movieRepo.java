// Student Name: Ayaan Mohammed
// Student ID: 991720524
package com.example.a2ayaanmohammed.repo;

import com.example.a2ayaanmohammed.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface movieRepo extends JpaRepository<Movie, Integer> {
    List<Movie> findByTitleContainingIgnoreCase(String title);
    List<Movie> findByGenreContainingIgnoreCase(String genre);
}
