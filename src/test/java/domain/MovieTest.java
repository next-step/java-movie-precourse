package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static domain.TestFixtures.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("영화(Movie) 테스트")
class MovieTest {

    @Test
    @DisplayName("영화는 제목, 상영 길이, 상영 기간을 가진다")
    void 영화는_제목과_상영_길이와_상영_기간을_가진다() {
        // when
        Movie movie = Movies.귀멸의_칼날;

        // then
        assertThat(movie.title()).isEqualTo("극장판 귀멸의 칼날: 무한성편");
        assertThat(movie.runtime().value()).isEqualTo(155);
        assertThat(movie.screeningPeriod().startDate()).isEqualTo(ScreeningPeriods.DEFAULT.startDate());
        assertThat(movie.screeningPeriod().endDate()).isEqualTo(ScreeningPeriods.DEFAULT.endDate());
    }

    @Test
    @DisplayName("특정 날짜가 상영 기간에 포함되는지 확인할 수 있다")
    void 특정_날짜가_상영_기간에_포함되는지_확인할_수_있다() {
        // given
        Movie movie = Movies.귀멸의_칼날;

        // when & then
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 9, 1))).isTrue();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 8, 22))).isTrue();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 9, 30))).isTrue();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 8, 21))).isFalse();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 10, 1))).isFalse();
    }
}