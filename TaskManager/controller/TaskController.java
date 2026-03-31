package TaskManager.controller;

import TaskManager.repository.FileService;
import TaskManager.service.TaskService;

import java.util.Objects;
import java.util.Scanner;

public class TaskController {
    static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        TaskService taskService = new TaskService();
        FileService fileService = new FileService();

        Objects.equals(fileService.getClass(), fileService.upload(taskService.tasks));

        int option;

        do {
            System.out.println("\n1 - Add your task: ");
            System.out.println("2 - List all tasks");
            System.out.println("3 - Remove a task");
            System.out.println("4 - Exit");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.println("Print a description to the task: ");
                    String description = scanner.nextLine();
                    taskService.addTask(description);
                    break;
                case 2:
                    taskService.listTask();
                    break;
                case 3:
                    System.out.println("Index: ");
                    taskService.complete(scanner.nextInt());
                    break;
                case 4:
                    System.out.println("Index: ");
                    taskService.remove(scanner.nextInt());
                    break;}

            } while (option != 0);
            fileService.save(taskService.tasks);
            scanner.close();
        }
    }

