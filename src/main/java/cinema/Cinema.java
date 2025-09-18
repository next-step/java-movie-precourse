package cinema;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cinema {

    private final LocalDateTime opening;
    private final LocalDateTime closing;
    private final Map<String, List<Screening>> screeningsByMovie;

    public Cinema(LocalDateTime opening, LocalDateTime closing) {
        this.opening = opening;
        this.closing = closing;
        this.screeningsByMovie = new HashMap<>();
    }

    public boolean addMovie(String title, Duration runningTime, Money fee) {
        try {
            Movie movie = new Movie(title, runningTime, fee);
            List<Screening> screenings = generateScreenings(movie);
            screeningsByMovie.put(title, screenings);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public Screening findScreeningByTitleAndStartTime(String title, LocalDateTime startTime) {
        List<Screening> screenings = screeningsByMovie.get(title);
        if (screenings == null) {
            throw new IllegalArgumentException("[ERROR] 해당 영화가 존재하지 않습니다: " + title);
        }

        return screenings.stream()
                .filter(screening -> screening.getStartTime().equals(startTime))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("[ERROR] 해당 영화에 해당 시간의 상영이 없습니다: " + startTime));
    }

    // 운영시간 내에서 연속 회차 자동 생성
    private List<Screening> generateScreenings(Movie movie) {
        List<Screening> screenings = new ArrayList<>();
        Duration slot = movie.getRunningTime();     // 러닝타임

        LocalDateTime cur = opening;
        while (!cur.plus(slot).isAfter(closing)) {  // 종료가 마감 이내일 때만 생성
            screenings.add(new Screening(movie, cur));
            cur = cur.plus(slot);                   // 다음 회차 시작 시각으로 전진
        }

        return screenings;
    }

}
