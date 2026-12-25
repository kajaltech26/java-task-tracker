import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager("tasks.txt");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Task Tracker ---");
            System.out.println("1. Add task");
            System.out.println("2. View tasks");
            System.out.println("3. Mark task completed");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine().trim();
                    if (!title.isEmpty()) {
                        manager.addTask(title);
                    } else {
                        System.out.println("Title cannot be empty.");
                    }
                    break;
                case "2":
                    manager.listTasks();
                    break;
                case "3":
                    System.out.print("Enter task ID: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        manager.completeTask(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }
                    break;
                case "4":
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}