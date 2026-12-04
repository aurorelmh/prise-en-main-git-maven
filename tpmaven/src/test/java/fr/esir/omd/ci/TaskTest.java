package fr.esir.omd.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Unit test for the tasks.
 */
@DisplayName("Task test")
public class TaskTest {

    private Task task;

    /**
     * Add a test task to the list (check that the file was created).
     */
    @Test
    @DisplayName("Create a task via the constructor")
    void testCreateTask() {
        String title = "Test task via constructor";
        String desc = "This is a test task, testing the constructor";
        boolean compl = false;
        task = new Task(title, desc, compl);

        assertEquals(task.getTitle(), title);
        assertEquals(task.getDescription(), desc);
        assertEquals(task.isCompleted(), compl);
    }

    /**
     * Add a test task to the list (check that the file was created).
     */
    @Test
    @DisplayName("Add a task via the setters")
    void testSetTask() {
        String title = "Test task via setters";
        String desc = "This is a test task, testing the attributes setters";
        boolean compl = true;
        Task task = new Task("", "", false);
        task.setTitle(title);
        task.setDescription_(desc);
        task.setCompleted(compl);

        assertEquals(task.getTitle(), title);
        assertEquals(task.getDescription(), desc);
        assertEquals(task.isCompleted(), compl);
    }

}
