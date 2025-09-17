package com.example.precourse.Theater;

import java.time.LocalTime;

public class Theater {

    private Long theaterId;
    private String name;
    private int row;
    private int col;
    private LocalTime openTime;
    private LocalTime closeTime;

    public Theater(Long theaterId, String name, int row, int col, LocalTime openTime, LocalTime closeTime) {
        this.theaterId = theaterId;
        this.name = name;
        this.row = row;
        this.col = col;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }

    public Long getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(Long theaterId) {
        this.theaterId = theaterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public LocalTime getOpenTime() {
        return openTime;
    }

    public void setOpenTime(LocalTime openTime) {
        this.openTime = openTime;
    }

    public LocalTime getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(LocalTime closeTime) {
        this.closeTime = closeTime;
    }
}
