package com.example.precourse.Movie;

import java.util.List;

public class MovieServiceImpl implements MovieService{

    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public void register(Movie movie) {
        movieRepository.save(movie);
    }

    @Override
    public Movie findMovie(Long movieId) {
        return movieRepository.findById(movieId);
    }

    @Override
    public List<Movie> findAllMovie() {
        return movieRepository.findAll();
    }
}
