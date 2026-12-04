import java.time.*;

public class Main {
    public static void main(String[] args) {

        // 1. LocalDate
        System.out.println("LocalDate");

        LocalDate date = LocalDate.now();
        LocalDate d1 = LocalDate.of(2026, 12, 4);
        LocalDate d2 = LocalDate.parse("2026-12-25");

        System.out.println("Today: " + date);
        System.out.println("Specific date: " + d1);
        System.out.println("Parsed date: " + d2);

        System.out.println("Day: " + d1.getDayOfMonth());
        System.out.println("Month: " + d1.getMonth());
        System.out.println("Year: " + d1.getYear());
        System.out.println("Day of week: " + d1.getDayOfWeek());

        System.out.println("After 5 days: " + d1.plusDays(5));
        System.out.println("Before 5 days: " + d1.minusDays(5));
        System.out.println("After 2 months: " + d1.plusMonths(2));
        System.out.println("After 1 year: " + d1.plusYears(1));

        System.out.println("Is before: " + d1.isBefore(d2));
        System.out.println("Is after: " + d1.isAfter(d2));
        System.out.println("Is equal: " + d1.isEqual(d2));
        System.out.println("Leap year: " + d1.isLeapYear());


        // 2. LocalTime
        System.out.println("\nLocalTime");

        LocalTime time = LocalTime.now();
        LocalTime t1 = LocalTime.of(10, 30, 20);
        LocalTime t2 = LocalTime.parse("12:30:00");

        System.out.println("Current time: " + time);
        System.out.println("Specific time: " + t1);
        System.out.println("Parsed time: " + t2);

        System.out.println("Hour: " + t1.getHour());
        System.out.println("Minute: " + t1.getMinute());
        System.out.println("Second: " + t1.getSecond());

        System.out.println("After 12 hours: " + t1.plusHours(12));
        System.out.println("Before 67 hours: " + t1.minusHours(67));
        System.out.println("After 25 minutes: " + t1.plusMinutes(25));
        System.out.println("Before 15 minutes: " + t1.minusMinutes(15));

        System.out.println("Is before: " + t1.isBefore(t2));
        System.out.println("Is after: " + t1.isAfter(t2));


        // 3. LocalDateTime
        System.out.println("\nLocalDateTime");

        LocalDateTime dt = LocalDateTime.now();

        LocalDateTime dt1 =
            LocalDateTime.of(2026, 12, 4, 10, 30);

        LocalDateTime dt2 =
            LocalDateTime.parse("2026-12-25T12:30");

        System.out.println("Current date and time: " + dt);
        System.out.println("Specific date and time: " + dt1);
        System.out.println("Parsed date and time: " + dt2);

        System.out.println("Only date: " + dt1.toLocalDate());
        System.out.println("Only time: " + dt1.toLocalTime());

        System.out.println("After 26 days: " + dt1.plusDays(26));
        System.out.println("Before 90 days: " + dt1.minusDays(90));
        System.out.println("After 36 hours: " + dt1.plusHours(36));
        System.out.println("Before 2 months: " + dt1.minusMonths(2));

        System.out.println("Change year: " + dt1.withYear(2027));
        System.out.println("Change month: " + dt1.withMonth(6));

        System.out.println("Is before: " + dt1.isBefore(dt2));
        System.out.println("Is after: " + dt1.isAfter(dt2));


        // 4. Instant
        System.out.println("\nInstant");

        Instant instant = Instant.now();
        Instant i1 = Instant.parse("2026-12-04T07:00:00Z");

        System.out.println("Current timestamp: " + instant);
        System.out.println("Parsed timestamp: " + i1);

        System.out.println("After 89 seconds: " + i1.plusSeconds(89));
        System.out.println("Before 60 seconds: " + i1.minusSeconds(60));

        System.out.println("Epoch milliseconds: " + i1.toEpochMilli());
        System.out.println("Epoch seconds: " + i1.getEpochSecond());


        // 5. Duration
        System.out.println("\nDuration");

        LocalTime start = LocalTime.of(9, 30);
        LocalTime end = LocalTime.of(12, 30);

        Duration dur = Duration.between(start, end);

        System.out.println("Start time: " + start);
        System.out.println("End time: " + end);

        System.out.println("Hours: " + dur.toHours());
        System.out.println("Minutes: " + dur.toMinutes());
        System.out.println("Seconds: " + dur.toSeconds());

        System.out.println("Create 5 hours: " + Duration.ofHours(5));
        System.out.println("Create 30 minutes: " + Duration.ofMinutes(30));

        System.out.println("Is negative: " + dur.isNegative());
        System.out.println("Is zero: " + dur.isZero());


        // 6. Period
        System.out.println("\n----- Period -----");

        LocalDate startDate = LocalDate.of(2023, 6, 1);
        LocalDate endDate = LocalDate.of(2026, 12, 4);

        Period p = Period.between(startDate, endDate);

        System.out.println("Start date: " + startDate);
        System.out.println("End date: " + endDate);

        System.out.println("Years: " + p.getYears());
        System.out.println("Months: " + p.getMonths());
        System.out.println("Days: " + p.getDays());

        System.out.println("Create 2 years: " + Period.ofYears(2));
        System.out.println("Create 6 months: " + Period.ofMonths(6));
        System.out.println("Create 10 days: " + Period.ofDays(10));

        System.out.println("Total months: " + p.toTotalMonths());
        System.out.println("Is negative: " + p.isNegative());
    }
}