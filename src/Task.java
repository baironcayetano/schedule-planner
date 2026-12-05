import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Task {

    public enum Status { PENDING, COMPLETED, FAILED }

    private final int id;
    private String title;
    private LocalDate dueDate;
    private Status status;

    public Task(int id, String title, LocalDate dueDate, Status status) {
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
        this.status = status;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public LocalDate getDueDate() { return dueDate; }
    public Status getStatus() {
        //evaluate dueDate
        //if the task has a due date < current time means
        //that the user has not completed the task which mains FAILED
        if(dueDate.isBefore(LocalDate.now()) && !status.equals(Status.FAILED)){
            setStatus(Status.FAILED);
            return Status.FAILED;
        }
        return status;
    }

    public void setTitle(String title) { this.title = title; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setStatus(Status status) { this.status = status; }

    /** Convert a task into a CSV line. The title goes inside "" to support ','*/
    public String toCsv() {
        String safeTitle = "\"" + title.replace("\"", "\"\"") + "\"";
        return id + "," + safeTitle + "," + dueDate + "," + status;
    }

    /** Creates a task from a CSV line. Throws IllegalArgumentException if the line is invalid. */
    public static Task fromCsv(String line) {
        List<String> parts = splitCsvLine(line);
        if (parts.size() != 4) {
            throw new IllegalArgumentException("Invalid CSV line: " + line);
        }
        try {
            return new Task(
                    Integer.parseInt(parts.get(0).trim()),
                    parts.get(1),
                    LocalDate.parse(parts.get(2).trim()),
                    Status.valueOf(parts.get(3).trim()));
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("Invalid CSV line: " + line, e);
        }
    }

    /** Splits a CSV line while respecting quotes ("" inside quotes = one quote). */
    private static List<String> splitCsvLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(c);
                }
            } else if (c == '"') {
                inQuotes = true;
            } else if (c == ',') {
                result.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        result.add(current.toString());
        return result;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-30s | Due Date: %s | %s", id, title, dueDate, getStatus());
    }
}
