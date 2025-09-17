package domain;

public class Movie {
    public long id;
    public String title;
    public int runningTime;

    public Movie(long id, String title, int runningTime) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("영화의 제목은 비어있을 수 없습니다.");
        if (runningTime <= 0) throw new IllegalArgumentException("영화의 상영 시간은 0보다 큰 정수여야 합니다.");
        this.id = id;
        this.title = title;
        this.runningTime = runningTime;
    }
}
