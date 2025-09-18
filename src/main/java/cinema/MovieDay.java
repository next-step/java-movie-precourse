package cinema;

public enum MovieDay {

    TEN(10),
    TWENTY(20),
    THIRTY(30);

    private final int dayOfMonth;

    MovieDay(int dayOfMonth) {
        this.dayOfMonth = dayOfMonth;
    }

    public int getDayOfMonth() {
        return dayOfMonth;
    }

    public static boolean isMovieDay(int day) {
        for (MovieDay movieDay : values()) {
            if (movieDay.dayOfMonth == day) {
                return true;
            }
        }
        return false;
    }

}
