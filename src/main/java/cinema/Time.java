package cinema;

public class Time {

    private final Integer hh;
    private final Integer mm;

    public Time(String time) {
        validate(time);

        String[] hhMm = time.split(":");
        this.hh = Integer.parseInt(hhMm[0]);
        this.mm = Integer.parseInt(hhMm[1]);
    }

    private void validate(String time) {
        try {
            String[] hhMm = time.split(":");
            int hh = Integer.parseInt(hhMm[0]);
            int mm = Integer.parseInt(hhMm[1]);

            if (hh < 0 || 24 <= hh || mm < 0 || 59 <= mm) {
                throw new IllegalArgumentException("[ERROR] 시간은 00:00~23:59 형식입니다.");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 올바르지 않은 시간 입력입니다.");
        }
    }

}
