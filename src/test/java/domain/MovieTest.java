package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("영화(Movie) 테스트")
class MovieTest {

    @Test
    @DisplayName("영화는 제목, 상영 길이, 상영 기간을 가진다")
    void 영화는_제목과_상영_길이와_상영_기간을_가진다() {
        // given
        String title = "극장판 귀멸의 칼날: 무한성편";
        int runtimeMinutes = 155;
        LocalDate startDate = LocalDate.of(2025, 8, 22);
        LocalDate endDate = LocalDate.of(2025, 9, 30);

        // when
        Movie movie = new Movie(title, runtimeMinutes, startDate, endDate);

        // then
        assertThat(movie.title()).isEqualTo("극장판 귀멸의 칼날: 무한성편");
        assertThat(movie.runtimeMinutes()).isEqualTo(155);
        assertThat(movie.startDate()).isEqualTo(startDate);
        assertThat(movie.endDate()).isEqualTo(endDate);
    }

    @Test
    @DisplayName("상영 길이는 1분 이상이어야 한다")
    void 상영_길이는_1분_이상이어야_한다() {
        // given
        String title = "극장판 귀멸의 칼날: 무한성편";
        int invalidRuntime = 0;
        LocalDate startDate = LocalDate.of(2025, 8, 22);
        LocalDate endDate = LocalDate.of(2025, 9, 30);

        // when & then
        assertThatThrownBy(() -> new Movie(title, invalidRuntime, startDate, endDate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 길이");
    }

    @Test
    @DisplayName("상영 종료일은 시작일보다 이후여야 한다")
    void 상영_종료일은_시작일보다_이후여야_한다() {
        // given
        String title = "극장판 귀멸의 칼날: 무한성편";
        int runtimeMinutes = 155;
        LocalDate startDate = LocalDate.of(2025, 9, 30);
        LocalDate endDate = LocalDate.of(2025, 8, 22);  // 시작일보다 이전

        // when & then
        assertThatThrownBy(() -> new Movie(title, runtimeMinutes, startDate, endDate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 기간");
    }

    @Test
    @DisplayName("특정 날짜가 상영 기간에 포함되는지 확인할 수 있다")
    void 특정_날짜가_상영_기간에_포함되는지_확인할_수_있다() {
        // given
        Movie movie = new Movie("극장판 귀멸의 칼날: 무한성편", 155,
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30));

        // when & then
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 9, 1))).isTrue();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 8, 22))).isTrue();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 9, 30))).isTrue();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 8, 21))).isFalse();
        assertThat(movie.isScreeningOn(LocalDate.of(2025, 10, 1))).isFalse();
    }
}