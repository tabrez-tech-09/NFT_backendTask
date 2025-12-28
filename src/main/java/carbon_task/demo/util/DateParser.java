package carbon_task.demo.util;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DateParser {

    private static final List<DateTimeFormatter> formats = List.of(
            DateTimeFormatter.ofPattern("yyyy/MM/dd"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("dd-MM-yyyy")
    );

    public static Instant parse(String input) {

        if (input == null || input.isBlank()) {
            return Instant.now();
        }

        // Try ISO instant first
        try {
            return Instant.parse(input);
        } catch (Exception ignored) {}

        // Try date-only formats
        for (DateTimeFormatter f : formats) {
            try {
                LocalDate d = LocalDate.parse(input, f);
                return d.atStartOfDay(ZoneOffset.UTC).toInstant();
            } catch (Exception ignored) {}
        }

        // Final fallback for malformed data
        return Instant.now();
    }
}
