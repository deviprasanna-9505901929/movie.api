package com.dev.movieapi.service;

import com.dev.movieapi.model.Movie;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    private List<Movie> movieList = new ArrayList<>();
    private Long idCounter = 1L;

    // Add movie
    public Movie addMovie(Movie movie) {
        movie.setId(idCounter++);
        movieList.add(movie);
        return movie;
    }

    // Get movie by id
    public Movie getMovieById(Long id) {
        for (Movie m : movieList) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }
}