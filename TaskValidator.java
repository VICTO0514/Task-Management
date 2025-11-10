package validator;

public class TaskValidator {

    public void validateTitle(String title) {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Task title cannot be empty");
        if (title.length() < 3)
            throw new IllegalArgumentException("Task title must be ≥ 3 characters");
        if (title.length() > 120)
            throw new IllegalArgumentException("Task title max length 120");
    }

    public void validateStatus(String status) {
        switch(status.toUpperCase()) {
            case "TODO":
            case "IN_PROGRESS":
            case "DONE":
            case "BLOCKED":
                return;
            default:
                throw new IllegalArgumentException("Invalid status");
        }
    }

    public void validatePriority(String priority) {
        switch(priority.toUpperCase()) {
            case "LOW":
            case "MEDIUM":
            case "HIGH":
                return;
            default:
                throw new IllegalArgumentException("Invalid priority");
        }
    }
}
