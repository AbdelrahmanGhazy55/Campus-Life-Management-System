/**
 * Represents a single task with a name, a deadline and a priority.
 *
 * @author Abdelrahman Ghazy
 * @version v1.1
 */
public class Task
{
    private String task;      // what needs to be done
    private int day;
    private int month;
    private int year;
    private String priority;  // must be "Priority" or "Normal"

    /**
     * Creates a task.
     *
     * @param task     the task name
     * @param day      day of the deadline
     * @param month    month of the deadline
     * @param year     year of the deadline
     * @param priority "Priority" or "Normal" (not case sensitive)
     * @throws IllegalArgumentException if the priority is not one of those two values
     */
    public Task(String task, int day, int month, int year, String priority)
    {
        checkPriority(priority);
        this.task = task;
        this.day = day;
        this.month = month;
        this.year = year;
        this.priority = priority;
    }

    /**
     * Returns the task name.
     *
     * @return the task name
     */
    public String getTask()
    {
        return task;
    }

    /**
     * Returns the deadline as one number in the form YYYYMMDD, for example 20251210.
     * Comparing two of these numbers compares the dates correctly, which makes
     * sorting by deadline simple.
     *
     * @return the deadline as a comparable number
     */
    public int getDeadline()
    {
        return year * 10000 + month * 100 + day;
    }

    /**
     * Returns the priority.
     *
     * @return "Priority" or "Normal"
     */
    public String getPriority()
    {
        return priority;
    }

    /**
     * Replaces every detail of this task.
     * The priority is checked first, so a bad value leaves the task unchanged.
     *
     * @throws IllegalArgumentException if the priority is not valid
     */
    public void edit(String task, int day, int month, int year, String priority)
    {
        checkPriority(priority);
        this.task = task;
        this.day = day;
        this.month = month;
        this.year = year;
        this.priority = priority;
    }

    /**
     * Stops the program with a clear message if the priority is not allowed.
     */
    private static void checkPriority(String priority)
    {
        if (priority == null
                || !(priority.equalsIgnoreCase("Priority") || priority.equalsIgnoreCase("Normal")))
        {
            throw new IllegalArgumentException(
                    "Priority must be \"Priority\" or \"Normal\" but was: " + priority);
        }
    }

    /**
     * Formats the task as: name day/month/year priority
     */
    @Override
    public String toString()
    {
        return task + " " + day + "/" + month + "/" + year + " " + priority;
    }
}
