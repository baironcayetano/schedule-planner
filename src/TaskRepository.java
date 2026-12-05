import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Read and write tasks in a CSV file in the data folder */
public class TaskRepository implements Csv {

    public static final String DEFAULT_PATH = "data/tasks.csv";
    private static final String HEADER = "id,title,dueDate,status";

    private final Path file;

    public TaskRepository() {
        this(DEFAULT_PATH);
    }

    public TaskRepository(String path) {
        this.file = Paths.get(path);
    }

    /** Load all the task in a hashmap */
    public Map<Integer, Task> load() {
        Map<Integer, Task> tasks = new LinkedHashMap<>();
        try {
            if (Files.notExists(file)) {
                if (file.getParent() != null) {
                    Files.createDirectories(file.getParent());
                }
                Files.write(file, List.of(HEADER), StandardCharsets.UTF_8);
                return tasks;
            }

            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            // i = 1 to avoid the file headers
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.isBlank()) continue;
                try {
                    Task task = Task.fromCsv(line);
                    tasks.put(task.getId(), task);
                } catch (IllegalArgumentException e) {
                    Console.print("Ignored invalid line in CSV: " + line);
                }
            }
        } catch (IOException e) {
            Console.print("Error reading the CSV file: " + e.getMessage());
        }
        return tasks;
    }

    /** Rewrite the CSV file with the given tasks. */
    public boolean save(Collection<Task> tasks) {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (Task t : tasks) {
            lines.add(t.toCsv());
        }
        try {
            Files.write(file, lines, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            Console.print("Error saving the CSV file: " + e.getMessage());
            return false;
        }
    }
}
