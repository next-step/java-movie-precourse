package com.example.precourse.Seat;

public class Seat {

    private char row;
    private int col;
    private Grade grade;
    private boolean reserved;

    public Seat(char row, int col, Grade grade, boolean reserved) {
        this.row = row;
        this.col = col;
        this.grade = grade;
        this.reserved = reserved;
    }

    public char getRow() {
        return row;
    }

    public void setRow(char row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }
}
