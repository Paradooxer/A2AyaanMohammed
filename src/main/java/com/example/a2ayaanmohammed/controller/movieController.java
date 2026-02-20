// Student Name: Ayaan Mohammed
// Student ID: 991720524
package com.example.a2ayaanmohammed.controller;

import com.example.a2ayaanmohammed.model.Movie;
import com.example.a2ayaanmohammed.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class movieController {
    private final MovieService movieService;
    public movieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/")
    public String home(){
        return "index";
    }

    @GetMapping("/movies")
    public String listMovies(Model model){
        model.addAttribute("movies", movieService.getAllMovies());
        return "movies";
    }

    @GetMapping("/movies/add")
    public String ShowAddMovieForm(Model model){
        model.addAttribute("movie", new Movie());
        return "movie-form";
    }

    @PostMapping("/movies/save")
    public String saveMovies(@ModelAttribute("movie") Movie movie){
        movieService.saveMovie(movie);
        return "redirect:/movies";
    }

    @GetMapping("/movies/edit/{id}")
    public String ShowEditMovieForm(@PathVariable int id, Model model){
        Movie movie = movieService.getMovieById(id);
        if (movie==null) return "redirect:/movies";
        model.addAttribute("movie", movie);
        return "movie-form";
    }

    @GetMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable int id){
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }
}
