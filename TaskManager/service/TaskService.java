package TaskManager.service;

import TaskManager.model.Task;

import java.util.ArrayList;

public class TaskService {
    public final ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String description){
        Task task = new Task(description, false);
        tasks.add(task);
    }

    public void listTask(){
        for(Task task : tasks){
            System.out.println("Description :" + task.getDescription() + " - Completed: " + task.getCompleted(false));
        }
    }

    public void complete(int index){
        if(index >= 0 && index < tasks.size()){
            Task task = tasks.get(index);
            task.setCompleted(true);
        } else {
            System.out.println("Invalid Index.");
        }
    }

    public void remove(int index){
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        } else {
            System.out.println("Invalid Index.");
        }
    }
}
