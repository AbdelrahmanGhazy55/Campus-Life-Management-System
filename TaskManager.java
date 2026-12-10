import java.util.Comparator;
import java.util.LinkedList;

/**
 * Manages a list of tasks stored in a linked list.
 * Supports adding, deleting, editing, searching and sorting tasks.
 *
 * @author Abdelrahman Ghazy
 * @version v1.1
 */
public class TaskManager
{
    // LinkedList<Task> means every element is a Task, so no casting is needed
    private final LinkedList<Task> tasks;

    /**
     * Creates an empty task manager.
     */
    public TaskManager()
    {
        tasks = new LinkedList<>();
    }

    /**
     * Adds a task to the end of the list. O(1).
     */
    public void addTask(String task, int day, int month, int year, String priority)
    {
        tasks.add(new Task(task, day, month, year, priority));
    }

    /**
     * Deletes the task at the given position. O(n), because a linked list
     * has to walk to that position.
     *
     * @param index position of the task (0 is the first)
     * @return the task that was removed
     */
    public Task deleteTasks(int index)
    {
        return tasks.remove(index);
    }

    /**
     * Gets the task at the given position without removing it.
     *
     * @param index position of the task (0 is the first)
     * @return the task
     */
    public Task getTask(int index)
    {
        return tasks.get(index);
    }

    /**
     * Replaces the details of the task at the given position.
     */
    public void editTask(int index, String task, int day, int month, int year, String priority)
    {
        tasks.get(index).edit(task, day, month, year, priority);
    }

    /**
     * Searches the list for a task with the given name (ignoring upper/lower case).
     * This is a linear search, so it takes O(n).
     *
     * @param task the task name to look for
     * @return true if a task with that name exists
     */
    public boolean searchTask(String task)
    {
        // A for-each loop walks the list once. Using tasks.get(i) inside a normal
        // for loop would restart from the head each time and make this O(n^2).
        for (Task t : tasks)
        {
            if (t.getTask().equalsIgnoreCase(task))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Sorts the tasks so "Priority" tasks come before "Normal" ones.
     * Tasks with the same priority keep their current order.
     */
    public void sortByPriority()
    {
        insertionSort(Comparator.comparingInt(t -> priorityRank(t.getPriority())));
    }

    /**
     * Sorts the tasks from the earliest deadline to the latest.
     * Tasks with the same deadline keep their current order.
     */
    public void sortByDeadline()
    {
        insertionSort(Comparator.comparingInt(Task::getDeadline));
    }

    /**
     * Insertion sort, used by both sort methods so the logic is written only once.
     * It copies the list to an array, sorts the array, then rebuilds the list.
     * Time: O(n^2) in the worst case, close to O(n) if the list is almost sorted.
     * Because it only moves an item past ones that are strictly greater,
     * it is stable (equal items stay in their original order).
     *
     * @param order decides which of two tasks should come first
     */
    private void insertionSort(Comparator<Task> order)
    {
        Task[] list = tasks.toArray(new Task[0]);

        for (int i = 1; i < list.length; i++)
        {
            Task key = list[i];   // the task we are placing
            int j = i - 1;

            // Shift larger tasks one spot right to make room for key
            while (j >= 0 && order.compare(list[j], key) > 0)
            {
                list[j + 1] = list[j];
                j--;
            }
            list[j + 1] = key;
        }

        tasks.clear();
        for (Task t : list)
        {
            tasks.add(t);
        }
    }

    /**
     * Prints every task on its own line.
     */
    public void printTasks()
    {
        for (Task t : tasks)
        {
            System.out.println(t);
        }
    }

    /**
     * Turns a priority word into a number for sorting (smaller comes first).
     */
    private int priorityRank(String p)
    {
        if (p.equalsIgnoreCase("Priority")) return 1;
        if (p.equalsIgnoreCase("Normal")) return 2;
        return 3;
    }

    /**
     * Returns all tasks as text, one per line. It builds the text and returns it
     * instead of printing, so callers can decide what to do with it.
     */
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        for (Task t : tasks)
        {
            sb.append(t).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
