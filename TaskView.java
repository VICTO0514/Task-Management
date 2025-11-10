package view;

import model.Task;

import java.util.List;

public class TaskView {

    public void showMenu() {
        System.out.println("\n=== TASK MENU ===");
        System.out.println("1) Create task");
        System.out.println("2) List tasks");
        System.out.println("3) Update task status");
        System.out.println("4) Assign user to task");
        System.out.println("5) Delete task");
        System.out.println("0) Back to Project");
        System.out.print("Select option: ");
    }

    public void promptTitle() {
        System.out.print("Enter task title: ");
    }

    public void promptDescription() {
        System.out.print("Enter description: ");
    }

    public void promptStatus() {
        System.out.print("Enter status (TODO / IN_PROGRESS / DONE / BLOCKED): ");
    }

    public void promptPriority() {
        System.out.print("Enter priority (LOW / MEDIUM / HIGH): ");
    }

    public void promptDueDate() {
        System.out.print("Enter due date (yyyy-mm-dd): ");
    }

    public void promptTaskId() {
        System.out.print("Enter task ID: ");
    }

    public void promptUserIdToAssign() {
        System.out.print("Enter user ID to assign: ");
    }

    public void showList(List<Task> list) {
        System.out.println("\n--- Tasks ---");
        if(list.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (Task t : list) {
            System.out.println(t.getTaskId() + " - " + t.getTitle() + " (" + t.getStatus() + ") priority=" + t.getPriority());
        }
    }

    public void showCreated() {
        System.out.println("Task created!");
    }

    public void showUpdated() {
        System.out.println("Task updated!");
    }

    public void showDeleted() {
        System.out.println("Task deleted!");
    }

    public void showAssigned() {
        System.out.println("User assigned to task!");
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }

    public void showInvalid() {
        System.out.println("Invalid option!");
    }
}
