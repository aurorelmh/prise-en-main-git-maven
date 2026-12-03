package fr.esir.omd.ci;

public class Task {
    private String title;
    private String description;
    private boolean completed;

    public Task(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
    }
    
    /**
     * Getter for task title
     * @return title of the task
     */
    public String getTitle() {
        return title;
    }

    /**
     * Setter for task title
     * @param title of the task
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Getter for task description
     * @return description of the task
     */
    public String getDescription() {
        return description;
    }

    /**
     * Setter for task description
     * @param description of the task
     */
    public void setDescription_(String description) {
        this.description = description;
    }

    /**
     * Getter for task completion
     * @return whether a task is completed or not
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Setter for task completion
     * @param completed, whether a task is completed or not 
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

}
