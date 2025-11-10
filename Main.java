package main;
import model.Project;
import model.User;
import model.WorkSpace;
import java.sql.Connection;
import util.DBConnection;

import controller.AuthController;
import controller.ProjectController;
import controller.TaskController;
import controller.WorkspaceController;

import repository.UserRepository;
import repository.TaskRepository;
import repository.ProjectRepository;
import repository.WorkspaceRepository;

import service.UserService;
import service.ProjectService;
import service.TaskService;
import service.WorkspaceService;

import validator.UserValidator;
import validator.ProjectValidator;
import validator.TaskValidator;
import validator.WorkspaceValidator;

import view.AuthView;
import view.ProjectView;
import view.TaskView;
import view.WorkspaceView;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Connection conn = DBConnection.getConnection();

        UserRepository userRepo = new UserRepository(conn);
        WorkspaceRepository wsRepo = new WorkspaceRepository(conn);
        ProjectRepository projectRepo = new ProjectRepository(conn);
        TaskRepository taskRepo = new TaskRepository(conn);

        UserValidator userValidator = new UserValidator();
        WorkspaceValidator workspaceValidator = new WorkspaceValidator();
        ProjectValidator projectValidator = new ProjectValidator();
        TaskValidator taskValidator = new TaskValidator();

        UserService userService = new UserService(userRepo, userValidator);
        WorkspaceService workspaceService = new WorkspaceService(wsRepo, workspaceValidator);
        ProjectService projectService = new ProjectService(projectRepo, wsRepo, projectValidator);
        TaskService taskService = new TaskService(taskRepo, projectRepo, taskValidator);

        AuthView authView = new AuthView();
        WorkspaceView workspaceView = new WorkspaceView();
        ProjectView projectView = new ProjectView();
        TaskView taskView = new TaskView();

        AuthController authController = new AuthController(userService, authView, scanner);
        WorkspaceController workspaceController = new WorkspaceController(workspaceService, workspaceView, scanner);
        ProjectController projectController = new ProjectController(projectService, projectView, scanner);
        TaskController taskController = new TaskController(taskService, userService, taskView, scanner);

        while(true) {
            Optional<User> loggedUser = authController.showAuthMenu();
            if(loggedUser.isEmpty()) return;

            User currentUser = loggedUser.get();

            while(true) {
                Optional<WorkSpace> selectedWs = workspaceController.showMenu(currentUser);
                if(selectedWs.isEmpty()) break;

                while(true) {

                    Optional<Project> selectedProject = projectController.showMenu(currentUser, selectedWs.get());
                    if(selectedProject.isEmpty()) break;

                    taskController.showMenu(currentUser, selectedProject.get());
                }
            }
        }
    }
}
