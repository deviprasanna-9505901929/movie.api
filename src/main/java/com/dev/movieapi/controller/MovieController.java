package com.dev.movieapi.controller;

import com.dev.movieapi.model.Movie;
import com.dev.movieapi.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    // 1. Add new item
    @PostMapping
    public Movie addMovie(@Valid @RequestBody Movie movie) {
        return service.addMovie(movie);
    }

    // 2. Get item by id
    @GetMapping("/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return service.getMovieById(id);
    }
}