package com.example.precourse.Theater;

import java.util.List;

public interface TheaterService {

    void register(Theater theater);

    Theater findTheater(Long theaterId);

    List<Theater> findAllTheater();
}
