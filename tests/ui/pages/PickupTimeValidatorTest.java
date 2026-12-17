package ui.pages;

import data.AppException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class PickupTimeValidatorTest {
    private static final LocalDate TODAY = LocalDate.of(2026, 12, 31);
    private static int passed;

    public static void main(String[] args) {
        String morning = "Morning (8-10am)";
        boundary(morning, 10);
        boundary("Afternoon (1-3pm)", 15);
        boundary("Evening (5-7pm)", 19);
        check(TODAY.minusDays(1), morning, TODAY.atStartOfDay(), "Pickup date cannot");
        check(TODAY, null, TODAY.atTime(12, 0), "Please select a time slot.");
        System.out.println("Passed " + passed + " cases");
    }

    private static void boundary(String slot, int hour) {
        LocalDateTime cutoff = TODAY.atTime(hour, 0);
        String expired = slot.split(" ")[0] + " slot has already passed";
        check(TODAY, slot, cutoff.minusSeconds(1), "accepted");
        check(TODAY, slot, cutoff, expired);
        check(TODAY, slot, cutoff.plusSeconds(1), expired);
        check(TODAY.plusDays(1), slot, TODAY.atTime(23, 59), "accepted");
    }

    private static void check(LocalDate date, String slot, LocalDateTime now, String expected) {
        String actual = "accepted";
        try {
            PickupTimeValidator.validate(date, slot, now);
        } catch (AppException error) {
            actual = error.getMessage();
        }
        String result = now + " pickup=" + date + " " + slot
                + " expected=" + expected + " actual=" + actual;
        if (!actual.startsWith(expected)) throw new AssertionError(result);
        System.out.println("PASS " + result);
        passed++;
    }
}
