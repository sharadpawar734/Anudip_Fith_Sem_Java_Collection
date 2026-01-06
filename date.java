import java.time.LocalDate;
import java.time.LocalTime;

public class date {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
//        LocalDate today = new LocalDate.now();
        System.out.println(today);
        System.out.println(today.getDayOfMonth());
        System.out.println(today.getDayOfYear());
        System.out.println(today.getMonthValue());
        System.out.println(today.getDayOfYear());
        System.out.println(today.getYear());
        System.out.println(today.minusDays(2));

        LocalTime time = LocalTime.now();
        System.out.println(time.getHour());
    }
}
