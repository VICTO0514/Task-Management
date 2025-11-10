package view;

public class AuthView {

    public void showMenu() {
        System.out.println("\n=== AUTH MENU ===");
        System.out.println("1) Login");
        System.out.println("2) Register");
        System.out.println("0) Exit");
        System.out.print("Select option: ");
    }

    public void promptEmail() {
        System.out.print("Enter email: ");
    }

    public void promptPassword() {
        System.out.print("Enter password: ");
    }

    public void promptUsername() {
        System.out.print("Enter username: ");
    }

    public void showRegisterSuccess() {
        System.out.println("Registration successful!");
    }

    public void showGenericFail() {
        System.out.println("Operation failed.");
    }

    public void showLoginSuccess() {
    	System.out.println("Login successful!");
    }
    
    public void showInvalidCredentials() {
    	System.out.println("Invalid Credentails!,Try again.");
    }
    
    public void showNoEmail() {
    	System.out.println("No user registered with this email. Please register to login!");
    }
    
    public void showExit() {
        System.out.println("Exiting application...");
    }

    public void showInvalidOption() {
        System.out.println("Invalid option, try again.");
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }
}
