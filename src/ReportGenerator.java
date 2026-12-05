import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Generates the report of completed, failed, and pending tasks. */
public class ReportGenerator {

    public void print(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("There are no tasks to generate a report.");
            return;
        }

        Map<Task.Status, Integer> counts = new EnumMap<>(Task.Status.class);
        for (Task.Status s : Task.Status.values()) {
            counts.put(s, 0);
        }
        for (Task t : tasks) {
            counts.put(t.getStatus(), counts.get(t.getStatus())+1);
        }

        int total = tasks.size();
        int completed = counts.get(Task.Status.COMPLETED);
        int failed = counts.get(Task.Status.FAILED);
        int finished = completed + failed;

        System.out.println("\n===== REPORT =====");
        System.out.println("Total tasks     : " + total);
        System.out.println("Completed       : " + completed);
        System.out.println("Failed          : " + failed);
        System.out.println("Pending         : " + counts.get(Task.Status.PENDING));

        if (finished > 0) {
            System.out.printf("Completion rate : %.1f%% (of closed tasks)%n",
                    completed * 100.0 / finished);
        }

        if (failed > 0) {
            System.out.println("\nFailed tasks (where you can improve):");
            for (Task t : tasks) {
                if (t.getStatus() == Task.Status.FAILED) {
                    System.out.println("  - " + t);
                }
            }
        }
        System.out.println("==================");
    }
}
