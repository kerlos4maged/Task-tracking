
import java.util.List;
import java.util.Scanner;
import tasks.TaskMthods;
import tasks.TaskStatus;

public class App {
    public static void main(String[] args) throws Exception {

        try (Scanner sc = new Scanner(System.in)) {
            TaskMthods taskMthods = new TaskMthods();
            System.out.println("Task App Enter Method: ");
            System.out.println("1.Create  2.Read  3.Update  4.Delete");

            int operationNumber = Integer.parseInt(sc.nextLine().trim());

            switch (operationNumber) {
                case 1 -> {
                    System.out.println("Task name: ");
                    String name = sc.nextLine().trim();

                    System.out.println("Choose a status: ");
                    showStatus();
                    int statusNumber = sc.nextInt();
                    if (name.isEmpty() || name.contains("|") || statusNumber < 1 || statusNumber > 3) {
                        System.out.println("Invalid name or status");
                        break;
                    }
                    TaskStatus status = statusNumber == 1 ? TaskStatus.DONE
                            : statusNumber == 2 ? TaskStatus.INPROGRESS : TaskStatus.STARTED;
                    taskMthods.createTask(status, name);
                    System.out.println("Task created");
                }

                case 2 -> {
                    List<String> tasks = taskMthods.readTasks();

                    if (tasks.isEmpty()) {
                        System.out.println("No tasks yet");
                    }

                    for (String task : tasks) {
                        System.out.println(task);
                    }
                }

                case 3 -> {
                    System.out.println("Task name to update:");
                    String taskName = sc.nextLine().trim();

                    System.out.println("New name (press Enter to skip):");
                    String newName = sc.nextLine().trim();
                    if (newName.contains("|")) {
                        System.out.println("Name can't contain |");
                        break;
                    }
                    if (newName.isEmpty()) {
                        newName = null;
                    }

                    System.out.println("New status choose number (press Enter to skip):");
                    showStatus();
                    int taskStatus = Integer.parseInt(sc.nextLine().trim());
                    TaskStatus status = taskStatus == 1 ? TaskStatus.DONE
                            : taskStatus == 2 ? TaskStatus.INPROGRESS : TaskStatus.STARTED;
                    taskMthods.updateTask(taskName, newName, status);
                }

                case 4 -> {
                    System.out.println("Task name to delete:");
                    System.out.println(taskMthods.deleteTask(sc.nextLine().trim()));
                }

                default -> System.out.println("You entered an invalid operation, bye...");
            }
        }
    }

    static void showStatus() {
        TaskStatus[] statuses = TaskStatus.values();
        for (int i = 0; i < statuses.length; i++) {
            System.out.println((i + 1) + "." + statuses[i]);
        }
    }
}
