import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

class FrontDesk {
    private static final String VISIT_DURATION_FORMAT = "%dh %02dm";

    public LocalDate membershipEnd(final LocalDate start, final int months) {
        return start.plusMonths(months);
    }

    public Period membershipLength(final LocalDate start, final LocalDate end) {
        return Period.between(start, end);
    }

    public long daysLeft(final LocalDate today, final LocalDate end) {
        return Math.max(0, ChronoUnit.DAYS.between(today, end));
    }

    public Duration visitDuration(final LocalDateTime checkIn, final LocalDateTime checkOut) {
        return Duration.between(checkIn, checkOut);
    }

    public String formatVisit(final Duration visit) {
        return VISIT_DURATION_FORMAT.formatted(visit.toHours(), visit.toMinutesPart());
    }
}
