// Student Name: Ayaan Mohammed
// Student ID: 991720524
package com.example.a2ayaanmohammed.controller;

import com.example.a2ayaanmohammed.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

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
}
