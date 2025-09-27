import java.util.*;
import java.time.*;

// -------------------------
// Observer Pattern Interfaces
// -------------------------
interface Observer {
    void update(String message);
}

class ConsoleObserver implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[NOTIFICATION] " + message);
    }
}

// -------------------------
// Task Class
// -------------------------
class Task {
    private String description;
    private LocalTime startTime;
    private LocalTime endTime;
    private String priority;
    private boolean completed;

    public Task(String description, String startTime, String endTime, String priority) {
        this.description = description;
        this.startTime = parseTime(startTime);
        this.endTime = parseTime(endTime);
        this.priority = priority;
        this.completed = false;
    }

    private LocalTime parseTime(String timeStr) {
        try {
            return LocalTime.parse(timeStr);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error: Invalid time format. Use HH:MM (24-hour).");
        }
    }

    public String getDescription() {
        return description;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        String status = completed ? "✔" : "";
        return String.format("%s - %s: %s [%s] %s",
                startTime, endTime, description, priority, status);
    }
}

// -------------------------
// Factory Pattern
// -------------------------
class TaskFactory {
    public static Task createTask(String description, String startTime, String endTime, String priority) {
        return new Task(description, startTime, endTime, priority);
    }
}

// -------------------------
// Singleton Pattern: Schedule Manager
// -------------------------
class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks;
    private List<Observer> observers;

    private ScheduleManager() {
        tasks = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public static ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    public void attach(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        for (Observer obs : observers) {
            obs.update(message);
        }
    }

    public void addTask(Task task) {
        for (Task t : tasks) {
            boolean overlap = !(task.getEndTime().isBefore(t.getStartTime()) || task.getStartTime().isAfter(t.getEndTime()));
            if (overlap) {
                notifyObservers("Error: Task conflicts with existing task '" + t.getDescription() + "'.");
                return;
            }
        }
        tasks.add(task);
        tasks.sort(Comparator.comparing(Task::getStartTime));
        notifyObservers("Task '" + task.getDescription() + "' added successfully. No conflicts.");
    }

    public void removeTask(String description) {
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task t = iterator.next();
            if (t.getDescription().equalsIgnoreCase(description)) {
                iterator.remove();
                notifyObservers("Task '" + description + "' removed successfully.");
                return;
            }
        }
        notifyObservers("Error: Task not found.");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
        } else {
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    public void editTask(String oldDesc, Task newTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getDescription().equalsIgnoreCase(oldDesc)) {
                tasks.set(i, newTask);
                notifyObservers("Task '" + oldDesc + "' updated successfully.");
                return;
            }
        }
        notifyObservers("Error: Task not found.");
    }

    public void markCompleted(String description) {
        for (Task t : tasks) {
            if (t.getDescription().equalsIgnoreCase(description)) {
                t.markCompleted();
                notifyObservers("Task '" + description + "' marked as completed.");
                return;
            }
        }
        notifyObservers("Error: Task not found.");
    }

    public void viewByPriority(String priority) {
        boolean found = false;
        for (Task t : tasks) {
            if (t.getPriority().equalsIgnoreCase(priority)) {
                System.out.println(t);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No tasks with priority " + priority + ".");
        }
    }
}

// -------------------------
// Console Application
// -------------------------
public class AstronautScheduleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScheduleManager manager = ScheduleManager.getInstance();
        manager.attach(new ConsoleObserver());

        while (true) {
            System.out.println("\n--- Astronaut Daily Schedule Organizer ---");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View All Tasks");
            System.out.println("4. Edit Task");
            System.out.println("5. Mark Task as Completed");
            System.out.println("6. View Tasks by Priority");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Enter description: ");
                        String desc = scanner.nextLine();
                        System.out.print("Enter start time (HH:MM): ");
                        String st = scanner.nextLine();
                        System.out.print("Enter end time (HH:MM): ");
                        String et = scanner.nextLine();
                        System.out.print("Enter priority (High/Medium/Low): ");
                        String pr = scanner.nextLine();
                        Task task = TaskFactory.createTask(desc, st, et, pr);
                        manager.addTask(task);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "2":
                    System.out.print("Enter task description to remove: ");
                    String removeDesc = scanner.nextLine();
                    manager.removeTask(removeDesc);
                    break;

                case "3":
                    manager.viewTasks();
                    break;

                case "4":
                    System.out.print("Enter the description of the task to edit: ");
                    String oldDesc = scanner.nextLine();
                    try {
                        System.out.print("Enter new description: ");
                        String desc = scanner.nextLine();
                        System.out.print("Enter new start time (HH:MM): ");
                        String st = scanner.nextLine();
                        System.out.print("Enter new end time (HH:MM): ");
                        String et = scanner.nextLine();
                        System.out.print("Enter new priority: ");
                        String pr = scanner.nextLine();
                        Task newTask = TaskFactory.createTask(desc, st, et, pr);
                        manager.editTask(oldDesc, newTask);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "5":
                    System.out.print("Enter task description to mark completed: ");
                    String completeDesc = scanner.nextLine();
                    manager.markCompleted(completeDesc);
                    break;

                case "6":
                    System.out.print("Enter priority (High/Medium/Low): ");
                    String pr = scanner.nextLine();
                    manager.viewByPriority(pr);
                    break;

                case "7":
                    System.out.println("Exiting application. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }
}
