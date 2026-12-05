import java.util.Map;
import java.util.Collection;

/** Csv */
public interface Csv {
    public static final String DEFAULT_PATH = "data/tasks.csv";
    public static final String HEADER = "id,title,dueDate,status";

    public Map<Integer, Task> load();
    public boolean save(Collection<Task> tasks);
}
