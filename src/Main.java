import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final int OPTION_ADD = 1;
    private static final int OPTION_LIST = 2;
    private static final int OPTION_UPDATE = 3;
    private static final int OPTION_REMOVE = 4;
    private static final int OPTION_REPORT = 5;
    private static final int OPTION_EXIT = 6;

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        TaskManager manager = getTaskManager();
        ReportGenerator report = new ReportGenerator();

        boolean running = true;
        while (running) {
            printMenu();
            Integer option = readInt("Choose an option: ");
            if (option == null) {
                break;
            }

            switch (option) {
                case OPTION_ADD -> addTask(manager);
                case OPTION_LIST -> listTasks(manager);
                case OPTION_UPDATE -> updateTask(manager);
                case OPTION_REMOVE -> removeTask(manager);
                case OPTION_REPORT -> report.print(manager.listAll());
                case OPTION_EXIT -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
        System.out.println("Good Bye!");
    }

    /** Choose the correct task manager depending on the OS and selects the correct notification system */
    private static TaskManager getTaskManager(){
        String osName = System.getProperty("os.name","").toLowerCase();

        //display warning that notifications are only supported on linux
        if(!osName.contains("linux")){
            System.out.println("WARNING: This OS does not support notifications");
        }

        //Right now, it only supports notifications on linux.
        //In the future, if it supports more notifications
        //it will be added here

        //default - linux
        return new TaskManager(new TaskRepository(), new LinuxNotifier());
    }

    private static void printMenu() {
        System.out.println("\n=== TASK PLANNER ===");
        System.out.println("1. Add task");
        System.out.println("2. List task");
        System.out.println("3. Update task");
        System.out.println("4. Delete task");
        System.out.println("5. Watch report");
        System.out.println("6. Close");
    }

    private static void addTask(TaskManager manager) {
        String title = readLine("Title: ");
        if (title == null || title.isBlank()) {
            System.out.println("Title cannot be empty.");
            return;
        }
        LocalDate date = readDate("Deadline (YEAR-MONTH-DAY): ", false);
        if (date == null) return;

        Task task = manager.add(title.trim(), date);
        System.out.println("Task created with id" + task.getId());
    }

    private static void listTasks(TaskManager manager) {
        List<Task> tasks = manager.listAll();
        if (tasks.isEmpty()) {
            System.out.println("Empty. There are not any task.");
            return;
        }
        System.out.println();
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    private static void updateTask(TaskManager manager) {
        Integer id = readInt("Task's Id to update: ");
        if (id == null) return;

        Task current = manager.find(id);
        if (current == null) {
            System.out.println("There are not any task with Id " + id);
            return;
        }
        System.out.println("Current: " + current);
        System.out.println("(Leave empty to keep the current value)");

        String title = readLine("New Title: ");
        if (title != null && title.isBlank()) title = null;

        LocalDate date = readDate("New deadline (YEAR-MONTH-DAY): ", true);

        Task.Status status = null;
        String statusInput = readLine("NEW STATUS (PENDING / COMPLETED / FAILED): ");
        if (statusInput != null && !statusInput.isBlank()) {
            try {
                status = Task.Status.valueOf(statusInput.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid status. The update has been cancelled.");
                return;
            }
        }

        if (manager.update(id, title == null ? null : title.trim(), date, status)) {
            System.out.println("Task updated!");
        }
    }

    private static void removeTask(TaskManager manager) {
        Integer id = readInt("Task's Id to delete: ");
        if (id == null) return;

        if (manager.remove(id)) {
            System.out.println("Task deleted successfully!");
        } else {
            System.out.println("Task not found");
        }
    }

    // ---------- Read from console with validation ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    private static Integer readInt(String prompt) {
        String line = readLine(prompt);
        if (line == null) return null;
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            System.out.println("Debes escribir un número.");
            return -1; // invalid option; the menu handles it
        }
    }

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
