package com.example.precourse.Movie;

import java.util.List;

public interface MovieRepository {

    void save(Movie movie);

    Movie findById(Long movieId);

    List<Movie> findAll();
}
