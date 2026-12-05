import java.util.List;
import java.time.LocalDate;

public class Menu {
    private static final int OPTION_ADD = 1;
    private static final int OPTION_LIST = 2;
    private static final int OPTION_UPDATE = 3;
    private static final int OPTION_REMOVE = 4;
    private static final int OPTION_REPORT = 5;
    private static final int OPTION_EXIT = 6;

    public void run(TaskManager manager){
        boolean running = true;
        ReportGenerator report = new ReportGenerator();
        while (running) {
            printMenu();
            Integer option = Console.readInt("Choose an option: ");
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
                default -> Console.print("Invalid option.");
            }
        }

        Console.print("Good Bye!");
    }

    /** Prints the menu */
    private static void printMenu() {
        Console.print("\n=== TASK PLANNER ===");
        Console.print("1. Add task");
        Console.print("2. List task");
        Console.print("3. Update task");
        Console.print("4. Delete task");
        Console.print("5. Watch report");
        Console.print("6. Close");
    }

    /** Adds a new task */
    private static void addTask(TaskManager manager) {
        String title = Console.readLine("Title: ");
        if (title == null || title.isBlank()) {
            System.out.println("Title cannot be empty.");
            return;
        }
        LocalDate date = Console.readDate("Deadline (YEAR-MONTH-DAY): ", false);
        if (date == null) return;

        Task task = manager.add(title.trim(), date);
        Console.print("Task created with id" + task.getId());
    }

    /** Prints a lists of the saved tasks */
    private static void listTasks(TaskManager manager) {
        List<Task> tasks = manager.listAll();
        if (tasks.isEmpty()) {
            Console.print("Empty. There are not any task.");
            return;
        }
        Console.print("");
        for (Task t : tasks) {
            //in this case I won't use console.print
            //because t's type is Task and not a String
            System.out.println(t);
        }
    }

    /** Updates a task */
    private static void updateTask(TaskManager manager) {
        Integer id = Console.readInt("Task's Id to update: ");
        if (id == null) return;

        Task current = manager.find(id);
        if (current == null) {
            Console.print("There are not any task with Id " + id);
            return;
        }

        Console.print("Current: " + current);
        Console.print("(Leave empty to keep the current value)");

        String title = Console.readLine("New Title: ");
        if (title != null && title.isBlank()) title = null;

        LocalDate date = Console.readDate("New deadline (YEAR-MONTH-DAY): ", true);

        Task.Status status = null;
        String statusInput = Console.readLine("NEW STATUS (PENDING / COMPLETED / FAILED): ");
        if (statusInput != null && !statusInput.isBlank()) {
            try {
                status = Task.Status.valueOf(statusInput.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                Console.print("Invalid status. The update has been cancelled.");
                return;
            }
        }

        if (manager.update(id, title == null ? null : title.trim(), date, status)) {
            Console.print("Task updated successfully!");
        }
    }

    /** Removes a task */
    private static void removeTask(TaskManager manager) {
        Integer id = Console.readInt("Task's Id to delete: ");
        if (id == null) return;

        if (manager.remove(id)) {
            Console.print("Task deleted successfully!");
        } else {
            Console.print("Task not found");
        }
    }
}
