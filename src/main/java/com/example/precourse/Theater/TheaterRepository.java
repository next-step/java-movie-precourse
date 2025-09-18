package com.example.precourse.Theater;

import java.util.List;

public interface TheaterRepository {

    void save(Theater theater);

    Theater findById(Long theaterId);

    List<Theater> findAll();
}
