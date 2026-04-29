package pro1.reports.report4.reportDataModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateFormat {
    public String value;

    public LocalDate toLocalDate() {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(value.trim(), DateTimeFormatter.ofPattern("d.M.yyyy"));
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public boolean isValid() {
        return toLocalDate() != null;
    }
}