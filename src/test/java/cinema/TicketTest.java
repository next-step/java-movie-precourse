package cinema;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TicketTest {

    @Test
    void 티켓에는_올바른_시간_정보가_있어야_한다() {
        assertThrows(IllegalArgumentException.class,
                () -> {
                    Ticket wrong = new Ticket("영화", "1234", "A0");
                }
        );
    }

    @Test
    void 티켓에는_올바른_좌석_정보가_있어야_한다() {
        assertThrows(IllegalArgumentException.class,
                () -> {
                    Ticket wrong = new Ticket("영화", "12:34", "aa");
                }
        );
    }

}

