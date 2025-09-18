package com.example.precourse.Movie;

import java.util.List;

public interface MovieService {

    void register(Movie movie);

    Movie findMovie(Long movieId);

    List<Movie> findAllMovie();
}
