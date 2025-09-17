package com.example.precourse.Theater;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MemoryTheaterRepository implements TheaterRepository{

    private static Map<Long, Theater> theaterStore = new ConcurrentHashMap<>();

    @Override
    public void save(Theater theater) {
        theaterStore.put(theater.getTheaterId(), theater);
    }

    @Override
    public Theater findById(Long theaterId) {
        return theaterStore.get(theaterId);
    }

    @Override
    public List<Theater> findAll() {
        return new ArrayList<>(theaterStore.values());
    }
}
