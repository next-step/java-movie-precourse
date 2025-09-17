package com.example.precourse.Theater;

import java.util.List;

public class TheaterServiceImpl implements TheaterService {

    private final TheaterRepository theaterRepository;

    public TheaterServiceImpl(TheaterRepository theaterRepository) {
        this.theaterRepository = theaterRepository;
    }

    @Override
    public void register(Theater theater) {
        theaterRepository.save(theater);
    }

    @Override
    public Theater findTheater(Long theaterId) {
        return theaterRepository.findById(theaterId);
    }

    @Override
    public List<Theater> findAllTheater() {
        return theaterRepository.findAll();
    }
}
