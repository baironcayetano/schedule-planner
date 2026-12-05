import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Console{
    /** true when it's optional, an empty value returns null without throwing an exception. */
    private static LocalDate readDate(String prompt, boolean optional) {
        String line = readLine(prompt);
        if (line == null || (optional && line.isBlank())) return null;
        try {
            return LocalDate.parse(line.trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use the format YYYY-MM-DD.");
            return null;
        }
    }
}
