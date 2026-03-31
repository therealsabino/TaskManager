package TaskManager.repository;

import TaskManager.model.Task;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileService {

    private static final String FILE_NAME = "tasks.txt";

    public void save(ArrayList<Task> tasks){
      try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
          for(Task task : tasks){
              writer.write(task.getDescription() + "," + task.getCompleted(false));
              writer.newLine();
          }
      } catch (IOException e) {
          System.out.println("Error saving a task: " + e.getMessage());
      }
    }

    public Object upload(ArrayList<Task> tasks){
        try (BufferedReader reader = new BufferedReader(new java.io.FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String description = parts[0];
                    boolean completed = Boolean.parseBoolean(parts[1]);
                    Task task = new Task(description, completed);
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Files not found. " + e.getMessage());
        }

        return tasks;
    }
}
