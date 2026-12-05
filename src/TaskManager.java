import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Program logic: add, update, remove, and list tasks. */
public class TaskManager {

    private final Map<Integer, Task> tasks;   // fast lookup by id (HashMap)
    private final TaskRepository repository;
    private final Notifier notifier;

    public TaskManager(TaskRepository repository, Notifier notifier) {
        this.repository = repository;
        this.notifier = notifier;
        this.tasks = repository.load();
    }

    public Task add(String title, LocalDate dueDate) {
        Task task = new Task(nextId(), title, dueDate, Task.Status.PENDING);
        tasks.put(task.getId(), task);
        repository.save(tasks.values());
        notifier.send("Task created successfully", task.getTitle());
        return task;
    }

    /** Updates only the fields that are not null. Returns false if the id does not exist. */
    public boolean update(int id, String newTitle, LocalDate newDate, Task.Status newStatus) {
        Task task = tasks.get(id);
        if (task == null) return false;

        if (newTitle != null) task.setTitle(newTitle);
        if (newDate != null) task.setDueDate(newDate);
        if (newStatus != null) task.setStatus(newStatus);

        if (repository.save(tasks.values())) {
            notifier.send("Task updated successfully", task.getTitle());
        }
        return true;
    }

    public boolean remove(int id) {
        Task removed = tasks.remove(id);
        if (removed == null) return false;

        if (repository.save(tasks.values())) {
            notifier.send("Task deleted successfully", removed.getTitle());
        }
        return true;
    }

    public Task find(int id) {
        return tasks.get(id);
    }

    /** Returns a list (ArrayList) sorted by due date. */
    public List<Task> listAll() {
        List<Task> list = new ArrayList<>(tasks.values());
        list.sort((a, b) -> a.getDueDate().compareTo(b.getDueDate()));

        //This helps to save the values of the task and keep
        //consistency between their status and the due date.
        repository.save(tasks.values());

        return list;
    }

    private int nextId() {
        int max = 0;
        for (int id : tasks.keySet()) {
            if (id > max) max = id;
        }
        return max + 1;
    }
}
