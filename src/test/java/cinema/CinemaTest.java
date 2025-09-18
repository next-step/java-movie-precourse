package cinema;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class CinemaTest {

    @Test
    void 영화관은_영화이름과_상영시간이_있으면_상영할_영화를_등록할_수_있다() {
        // 7시 ~ 23시까지 운영하는 영화관
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );

        boolean result = cinema.addMovie("영화", Duration.ofMinutes(150), new Money(15000));

        assertThat(result).isTrue();
    }

}
