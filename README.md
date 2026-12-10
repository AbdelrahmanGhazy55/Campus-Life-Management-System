# Campus Life Task Manager

The task manager module I wrote for our team's **Campus Life Management System**, a Data Structures and Algorithms course project at Rowan University. The full system helps incoming students organize university life, combining a task manager (linked list), an event planner (queue), a campus map (tree) and an undo history (stack). **This repository contains only my part, the task manager.**

## What it does

- Add a task with a name, a deadline and a priority (`Priority` or `Normal`)
- Delete or edit a task by its position in the list
- Search for a task by name (not case sensitive)
- Sort by priority, or by deadline from earliest to latest
- Reject invalid priorities with a clear error message

## Files

| File | Purpose |
|------|---------|
| `Task.java` | One task: name, deadline, priority. Validates the priority. |
| `TaskManager.java` | Stores tasks in a `LinkedList<Task>` and implements the operations above. |
| `TaskManagerDemo.java` | A short program that shows every feature working. |

## How to run

You need Java installed (any recent JDK).

```
cd src
javac *.java
java TaskManagerDemo
```

## Data structures and algorithms

| Operation | How it works | Time |
|-----------|--------------|------|
| Add | Append to the end of the linked list | O(1) |
| Delete / get / edit by index | Walk to the position | O(n) |
| Search | Linear search through the list | O(n) |
| Sort (priority or deadline) | Insertion sort, shared by both sort methods | O(n²) worst case |

Design notes:
- **Deadline as a number.** `getDeadline()` returns the date as `YYYYMMDD` (for example `20251210`), so two dates compare correctly with a single `>` check.
- **One sort, two orderings.** Both sort methods call the same insertion sort and pass in a `Comparator`, so the sorting logic is written once.
- **Stable sort.** Tasks with equal priority or deadline keep their original order.
- **Linked list trade-off.** Adding at the end is fast, but reaching a position takes O(n). That fits a to-do list that is added to often and rarely searched by index.

## Limitations and next steps

- Tasks live in memory only, so they are lost when the program ends.
- The sort is O(n²). That is fine for a personal task list, but Java's built-in `List.sort` or a merge sort would scale better.
- Dates are not checked for validity (for example, month 13).
- Possible next step: save and load tasks from a file.

## Author

Abdelrahman Ghazy — Computer Science student, Rowan University
