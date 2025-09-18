package cinema;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class TicketTest {

    @Test
    void 티켓에는_올바른_시간_정보가_있어야_한다() {
        assertThrows(DateTimeException.class,
                () -> {
                    Ticket wrong = new Ticket(
                            "영화",
                            LocalDateTime.of(2025, 9, 18, 25, 0),
                            "A0"
                    );
                }
        );
    }

    @Test
    void 티켓에는_올바른_좌석_정보가_있어야_한다() {
        assertThrows(IllegalArgumentException.class,
                () -> {
                    Ticket wrong = new Ticket(
                            "영화",
                            LocalDateTime.of(2025, 9, 18, 7, 0),
                            "aa"
                    );
                }
        );
    }

}
