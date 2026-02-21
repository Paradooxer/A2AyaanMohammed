// Student Name: Ayaan Mohammed
// Student ID: 991720524
package com.example.a2ayaanmohammed.controller;

import com.example.a2ayaanmohammed.model.Movie;
import com.example.a2ayaanmohammed.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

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
    public String listMovies(@RequestParam(required = false) String searchType,
                             @RequestParam(required = false) String keyword
                             ,Model model){
        model.addAttribute("movies", movieService.searchMovie(searchType, keyword));
        return "movies";
    }

    @GetMapping("/movies/details")
    public String showMovieDetail(@RequestParam int id, Model model){
        Movie movie = movieService.getMovieById(id);
        if (movie==null) return "redirect:/movies";
        model.addAttribute("movie", movie);
        return "details";
    }

    @GetMapping("/movies/add")
    public String ShowAddMovieForm(Model model){
        model.addAttribute("movie", new Movie());
        return "movie-form";
    }

    @PostMapping("/movies/save")
    public String saveMovies(@Valid @ModelAttribute("movie") Movie movie, BindingResult bindingResult){
        if (bindingResult.hasErrors()) return "movie-form";
        movieService.saveMovie(movie);
        return "redirect:/movies";
    }

    @GetMapping("/movies/edit")
    public String ShowEditMovieForm(@RequestParam int id, Model model){
        Movie movie = movieService.getMovieById(id);
        if (movie==null) return "redirect:/movies";
        model.addAttribute("movie", movie);
        return "movie-form";
    }

    @GetMapping("/movies/delete")
    public String deleteMovie(@RequestParam int id){
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }
}
