package com.example.precourse.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MemoryMovieRepository implements MovieRepository{

    private static Map<Long, Movie> movieStore = new ConcurrentHashMap<>();

    @Override
    public void save(Movie movie) {
        movieStore.put(movie.getMovieId(), movie);
    }

    @Override
    public Movie findById(Long movieId) {
        return movieStore.get(movieId);
    }

    @Override
    public List<Movie> findAll() {
        return new ArrayList<>(movieStore.values());
    }
}
