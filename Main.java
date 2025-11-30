import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Mini Payroll Management System");
        System.out.println("========================================");
        
        PayrollManager payrollManager = new PayrollManager();
        Scanner scanner = new Scanner(System.in);
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    payrollManager.addEmployee();
                    break;
                case "2":
                    payrollManager.displayAllEmployees();
                    break;
                case "3":
                    payrollManager.searchEmployee();
                    break;
                case "4":
                    payrollManager.updateEmployee();
                    break;
                case "5":
                    payrollManager.deleteEmployee();
                    break;
                case "6":
                    payrollManager.calculateSalary();
                    break;
                case "7":
                    payrollManager.displaySalaryReport();
                    break;
                case "8":
                    System.out.println("\nThank you for using Mini Payroll Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
        payrollManager.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== Main Menu ==========");
        System.out.println("1. Add Employee");
        System.out.println("2. Display All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Calculate Salary");
        System.out.println("7. Display Salary Report (All Employees)");
        System.out.println("8. Exit");
        System.out.println("===============================");
    }
}

