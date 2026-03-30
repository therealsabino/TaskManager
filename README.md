# TaskManager

A simple and efficient **Task Manager (To-Do List)** built in **Java**, running in the terminal.
This project was created to practice core Java concepts and simulate a real-world backend structure.

---

## Features

*  Add new tasks
*  List all tasks
*  Mark tasks as completed
*  Remove tasks
*  Save tasks to a file
*  Load tasks on startup

---

## Concepts Used

This project applies important Java fundamentals:

* Object-Oriented Programming (OOP)
* Classes and Objects
* Encapsulation (getters/setters)
* ArrayList
* Exception Handling (`try/catch`)
* File I/O (`BufferedReader`, `BufferedWriter`)
* Control Flow (`if/else`, `switch`, loops)

---

##  Project Structure

```
src.taskmanager
│
├── model/        # Data classes
│   └── Task.java
│
├── service/      # Business logic
│   └── TaskService.java
│
├── repository/   # File handling (persistence)
│   └── FileService.java
│
└── controller(main)/          # Application entry point
    └── TaskController.java
```

---

##  Example

```
1 - Add Task
2 - List Tasks
3 - Complete Task
4 - Remove Task
0 - Exit
```

---

##  Future Improvements

*  Add task priorities
*  Add due dates
*  Create a GUI (JavaFX or Swing)
*  Convert to REST API (Spring Boot)
*  Replace file storage with a database

---

## Purpose

This project is part of my learning journey in **Java Backend Development**, focusing on writing clean, organized, and scalable code.

---

##  Author

* Filomeno Sabino

---

##  Show your support

If you like this project, give it a ⭐️ on GitHub!
