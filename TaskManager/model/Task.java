package TaskManager.model;

public class Task {
    private String description;
    private boolean completed;

    public Task(String description, boolean completed){
        this.description = description;
        this.completed = false;
    }

    public String getDescription() {
        return description;
    }

    public boolean getCompleted(boolean completed) {
        return completed;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Task{" +
                "description='" + description + '\'' +
                ", completed=" + completed +
                '}';
    }
}
