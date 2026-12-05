import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/** Reads from console with validation */
public class Console{

    public static final Scanner scanner = new Scanner(System.in);

    /** Reads a string from the console */
    public static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    /** Reads an integer from the console */
    public static Integer readInt(String prompt) {
        String line = readLine(prompt);
        if (line == null) return null;
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            System.out.println("Write an integer number.");
            return -1; // invalid option; the menu handles it
        }
    }

    /** true when it's optional, an empty value returns null without throwing an exception. */
    public static LocalDate readDate(String prompt, boolean optional) {
        String line = readLine(prompt);
        if (line == null || (optional && line.isBlank())) return null;
        try {
            return LocalDate.parse(line.trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use the format YYYY-MM-DD.");
            return null;
        }
    }

    /** prints a string in the console */
    public static void print(String message){
        System.out.println(message);
    }
}
