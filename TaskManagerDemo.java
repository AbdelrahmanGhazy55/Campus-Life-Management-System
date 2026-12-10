/**
 * A small program that shows the Task Manager working on its own.
 * Run this file to see add, sort, search, edit and delete in action.
 *
 * @author Abdelrahman Ghazy
 */
public class TaskManagerDemo
{
    public static void main(String[] args)
    {
        TaskManager manager = new TaskManager();

        manager.addTask("Lab 10", 12, 10, 2025, "Normal");
        manager.addTask("Technical Writing Paper", 13, 5, 2025, "Priority");
        manager.addTask("Science Lab", 3, 7, 2025, "Priority");
        System.out.println("Added three tasks:");
        manager.printTasks();

        System.out.println("\nSorted by priority:");
        manager.sortByPriority();
        manager.printTasks();

        System.out.println("\nSorted by deadline:");
        manager.sortByDeadline();
        manager.printTasks();

        System.out.println("\nSearch \"Lab 10\": " + manager.searchTask("Lab 10"));
        System.out.println("Search \"Gym\": " + manager.searchTask("Gym"));

        System.out.println("\nEdit the last task:");
        manager.editTask(2, "Lab 10", 10, 10, 2025, "Priority");
        manager.printTasks();

        System.out.println("\nDelete the last task: " + manager.deleteTasks(2));

        System.out.println("\nTry an invalid priority:");
        try
        {
            manager.addTask("Bad task", 1, 1, 2026, "Urgent");
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
