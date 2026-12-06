package date.sec01;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Lec01LocalDateTime {

    public static final Logger log = LoggerFactory.getLogger(Lec01LocalDateTime.class);

    static void main() {
        var localDateTime1 = LocalDateTime.now();
        var localDateTime2 = LocalDateTime.now();
        log.info("Local DateTime");
        log.info("localDateTime1: {}", localDateTime1); //2026-12-06T17:45:16.083599400
        log.info("localDateTime1 == localDateTime2: {}", localDateTime1 == localDateTime2); //false
        log.info("localDateTime1.hashCode() == localDateTime2.hashCode(): {}", localDateTime1.hashCode() == localDateTime2.hashCode()); //false

        log.info("Local Date");
        var localDate1 = LocalDate.now();
        var localDate2 = LocalDate.now();
        log.info("localDate1: {}", localDate1); //2026-12-06
        log.info("localDate1==localDate2: {}", localDate1 == localDate2); //false
        log.info("localDate1.hashCode() == localDate2.hashCode(): {}", localDate1.hashCode() == localDate2.hashCode()); // true
    }
}
