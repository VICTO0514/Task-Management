package service;

import model.Task;
import model.User;
import repository.TaskRepository;
import repository.ProjectRepository;
import validator.TaskValidator;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TaskValidator taskValidator;

    public TaskService(TaskRepository taskRepo,
                       ProjectRepository projectRepo,
                       TaskValidator taskValidator) {
        this.taskRepository = taskRepo;
        this.projectRepository = projectRepo;
        this.taskValidator = taskValidator;
    }

    public boolean create(User requester, String name,int projectId,
                          String title, String description,
                          String status, String priority,
                          LocalDate dueDate) throws SQLException {

        var optProject = projectRepository.findByName(name);
        if (optProject.isEmpty()) {
            throw new IllegalArgumentException("Project not found");
        }
        taskValidator.validateTitle(title);
        taskValidator.validateStatus(status);
        taskValidator.validatePriority(priority);

        Task t = new Task();
        t.setProjectId(projectId);
        t.setTitle(title);
        t.setDescription(description);
        t.setStatus(status);
        t.setPriority(priority);
        t.setDueDate(dueDate);

        return taskRepository.create(t);
    }

    public Optional<Task> findByName(String title) throws SQLException {
        return taskRepository.findByName(title);
    }

    public boolean update(Task task) throws SQLException {
        taskValidator.validateTitle(task.getTitle());
        taskValidator.validateStatus(task.getStatus());
        taskValidator.validatePriority(task.getPriority());

        return taskRepository.update(task);
    }

    public boolean delete(Task task) throws SQLException {
        return taskRepository.delete(task.getTaskId());
    }

    public List<Task> listByProject(int projectId) throws SQLException {
        return taskRepository.findByProject(projectId);
    }

    public boolean assignUser(Task task, User userToAssign) throws SQLException {
        if(task == null || userToAssign == null) throw new IllegalArgumentException("Task or user cannot be null");
        return taskRepository.assignUser(task.getTaskId(), userToAssign.getUserId());
    }
}