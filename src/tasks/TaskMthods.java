package tasks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskMthods {

    private Path file = Path.of("tasks.txt");

    public TaskMthods() {
        // check if the file already found don't create it again
        try {
            if (!Files.exists(file)) {
                Files.createFile(file);
            }
        } catch (IOException e) {
            System.out.println("We have a problem in our database connection...");
        }
    }

    public void createTask(TaskStatus status, String name) throws IOException {
        List<String> lines = Files.readAllLines(file);

        int id = 1;
        if (!lines.isEmpty()) {
            String lastLine = lines.get(lines.size() - 1);
            String[] parts = lastLine.split("\\|");
            id = Integer.parseInt(parts[0]) + 1;
        }

        String task = id + "|" + name + "|" + status + "|" + LocalDate.now() + "\n";
        Files.writeString(file, task, StandardOpenOption.APPEND);
    }

    public List<String> readTasks() throws IOException {
        List<String> list = new ArrayList<>();

        if (!Files.exists(file)) {
            return list;
        }

        return Files.readAllLines(file);
    }

    public String updateTask(String taskName, String newName, TaskStatus newStatus) throws IOException {
        List<String> data = Files.readAllLines(file);

        for (int i = 0; i < data.size(); i++) {
            String[] parts = data.get(i).split("\\|"); // [id, name, status, date]
            if (parts[1].equals(taskName)) {
                if (newName != null) {
                    parts[1] = newName;
                }
                if (newStatus != null) {
                    parts[2] = newStatus.toString();
                }
                parts[3] = LocalDate.now().toString(); // updated date

                data.set(i, String.join("|", parts));
                Files.write(file, data);
                return "Task updated";
            }
        }

        return "Task not found";
    }

    public String deleteTask(String taskName) throws IOException {
        List<String> data = Files.readAllLines(file);

        for (int i = 0; i < data.size(); i++) {
            String[] parts = data.get(i).split("\\|");
            if (parts[1].equals(taskName)) {
                data.remove(i); // remove the line from the list
                Files.write(file, data); // rewrite the file
                return "Task deleted";
            }
        }

        return "task not found";
    }
}
