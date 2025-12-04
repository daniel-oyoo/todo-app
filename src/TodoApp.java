import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * TodoApp - A simple task management application
 *
 * Features:
 * - Create, view, update, and delete tasks
 * - Input validation and error handling
 * - No arbitrary task limits
 * - Clean separation of concerns
 */
public class TodoApp {

    /**
     * TaskManager - Handles all task operations
     */
    static class TaskManager {
        private ArrayList<String> tasks;

        public TaskManager() {
            this.tasks = new ArrayList<>();
        }

        public void createTask(String taskDescription) {
            if (taskDescription != null && !taskDescription.trim().isEmpty()) {
                tasks.add(taskDescription.trim());
                System.out.println(" Task added successfully!");
            } else {
                System.out.println(" Task description cannot be empty!");
            }
        }

        public void viewTasks() {
            if (tasks.isEmpty()) {
                System.out.println(" No tasks available.");
                return;
            }

            System.out.println("\n Your Tasks:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, tasks.get(i));
            }
        }

        public boolean updateTask(int taskNumber, String newDescription) {
            if (isValidTaskNumber(taskNumber)) {
                tasks.set(taskNumber - 1, newDescription.trim());
                System.out.println("✓ Task updated successfully!");
                return true;
            }
            return false;
        }

        public boolean deleteTask(int taskNumber) {
            if (isValidTaskNumber(taskNumber)) {
                tasks.remove(taskNumber - 1);
                System.out.println(" Task deleted successfully!");
                return true;
            }
            return false;
        }

        public int getTaskCount() {
            return tasks.size();
        }

        private boolean isValidTaskNumber(int taskNumber) {
            if (tasks.isEmpty()) {
                System.out.println(" No tasks available!");
                return false;
            }

            if (taskNumber < 1 || taskNumber > tasks.size()) {
                System.out.printf(" Invalid task number! Please choose between 1-%d%n", tasks.size());
                return false;
            }

            return true;
        }
    }

    /**
     * UserInterface - Handles all user interactions
     */
    static class UserInterface {
        private Scanner scanner;
        private TaskManager taskManager;

        public UserInterface() {
            this.scanner = new Scanner(System.in);
            this.taskManager = new TaskManager();
        }

        public void start() {
            displayWelcomeMessage();

            while (true) {
                displayMenu();
                int choice = getMenuChoice();
                processChoice(choice);
            }
        }

        private void displayWelcomeMessage() {
            System.out.println("=".repeat(40));
            System.out.println("        TODO APPLICATION");
            System.out.println("=".repeat(40));
        }

        private void displayMenu() {
            System.out.println("\n" + "═".repeat(40));
            System.out.println("MAIN MENU:");
            System.out.println("1. Create new task");
            System.out.println("2. View all tasks");
            System.out.println("3. Update a task");
            System.out.println("4. Delete a task");
            System.out.println("5. Exit");
            System.out.println("═".repeat(40));
        }

        private int getMenuChoice() {
            while (true) {
                try {
                    System.out.print("Enter your choice (1-5): ");
                    int choice = scanner.nextInt();
                    scanner.nextLine(); // Consume newline

                    if (choice >= 1 && choice <= 5) {
                        return choice;
                    } else {
                        System.out.println(" Please enter a number between 1 and 5!");
                    }
                } catch (InputMismatchException e) {
                    System.out.println(" Invalid input! Please enter a number.");
                    scanner.nextLine(); // Clear invalid input
                }
            }
        }

        private void processChoice(int choice) {
            switch (choice) {
                case 1:
                    createTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    exitApplication();
                    break;
            }
        }

        private void createTask() {
            System.out.println("\n" + "─".repeat(40));
            System.out.println("CREATE NEW TASK");
            System.out.print("Enter task description: ");
            String description = scanner.nextLine();
            taskManager.createTask(description);
        }

        private void viewTasks() {
            System.out.println("\n" + "─".repeat(40));
            System.out.println("VIEW TASKS");
            taskManager.viewTasks();
        }

        private void updateTask() {
            System.out.println("\n" + "─".repeat(40));
            System.out.println("UPDATE TASK");

            taskManager.viewTasks();

            if (taskManager.getTaskCount() > 0) {
                int taskNumber = getTaskNumber("update");
                System.out.print("Enter new task description: ");
                String newDescription = scanner.nextLine();

                if (!taskManager.updateTask(taskNumber, newDescription)) {
                    System.out.println(" Update failed!");
                }
            }
        }

        private void deleteTask() {
            System.out.println("\n" + "─".repeat(40));
            System.out.println("DELETE TASK");

            taskManager.viewTasks();

            if (taskManager.getTaskCount() > 0) {
                int taskNumber = getTaskNumber("delete");

                System.out.print("Are you sure you want to delete this task? (yes/no): ");
                String confirmation = scanner.nextLine().toLowerCase();

                if (confirmation.equals("yes") || confirmation.equals("y")) {
                    if (!taskManager.deleteTask(taskNumber)) {
                        System.out.println(" Deletion failed!");
                    }
                } else {
                    System.out.println("Deletion cancelled.");
                }
            }
        }

        private int getTaskNumber(String operation) {
            while (true) {
                try {
                    System.out.printf("Enter task number to %s: ", operation);
                    int taskNumber = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    return taskNumber;
                } catch (InputMismatchException e) {
                    System.out.println(" Invalid input! Please enter a number.");
                    scanner.nextLine(); // Clear invalid input
                }
            }
        }

        private void exitApplication() {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("Thank you for using TodoApp!");
            System.out.println("Exiting... ");
            System.out.println("=".repeat(40));
            scanner.close();
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.start();
    }
}