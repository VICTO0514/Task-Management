package view;

import model.WorkSpace;

import java.util.List;

public class WorkspaceView {

    public void showMenu() {
        System.out.println("\n--- WORKSPACE MENU ---  ");
        System.out.println("1) Create workspace");
        System.out.println("2) List my workspaces");
        System.out.println("3) Select workspace");
        System.out.println("0) Logout");
        System.out.print("Select option: ");
    }

    public void promptWorkspaceName() {
        System.out.print("Enter workspace name: ");
    }

    public void showList(List<WorkSpace> list) {
        System.out.println("\n--- Your Workspaces ---");
        if(list.isEmpty()) {
            System.out.println("No workspaces found.");
            return;
        }
        for (WorkSpace ws : list) {
            System.out.println("- " + ws.getName());
        }
    }

    public void showCreated() {
        System.out.println("Workspace created successfully!");
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }

    public void showInvalid() {
        System.out.println("Invalid option!");
    }
}
