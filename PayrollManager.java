import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PayrollManager {
    private List<Employee> employees;
    private Scanner scanner;
    
    public PayrollManager() {
        this.employees = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        loadEmployeesFromFile();
    }
    
    private void loadEmployeesFromFile() {
        employees = FileHandler.loadEmployees();
        if (employees.isEmpty()) {
            System.out.println("No existing employee records found. Starting with empty list.");
        } else {
            System.out.println("Loaded " + employees.size() + " employee record(s) from file.");
        }
    }
    
    private void saveEmployeesToFile() {
        if (FileHandler.saveEmployees(employees)) {
            System.out.println("Employee records saved successfully.");
        } else {
            System.out.println("Error saving employee records.");
        }
    }
    
    public void addEmployee() {
        System.out.println("\n=== Add New Employee ===");
        
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        
        if (findEmployeeById(id) != null) {
            System.out.println("Employee with ID " + id + " already exists!");
            return;
        }
        
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Enter Department: ");
        String department = scanner.nextLine().trim();
        
        System.out.print("Enter Base Salary: ");
        double baseSalary = getDoubleInput();
        
        Employee emp = new Employee(id, name, department, baseSalary);
        
        System.out.print("Enter Bonus (default 0): ");
        double bonus = getDoubleInput();
        emp.setBonus(bonus);
        
        System.out.print("Enter Deductions (default 0): ");
        double deductions = getDoubleInput();
        emp.setDeductions(deductions);
        
        employees.add(emp);
        FileHandler.appendEmployee(emp);
        System.out.println("Employee added successfully!");
    }
    
    public void displayAllEmployees() {
        System.out.println("\n=== All Employees ===");
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }
    
    public void searchEmployee() {
        System.out.println("\n=== Search Employee ===");
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        
        Employee emp = findEmployeeById(id);
        if (emp != null) {
            System.out.println("\nEmployee Found:");
            System.out.println(emp);
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }
    
    public void calculateSalary() {
        System.out.println("\n=== Calculate Salary ===");
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        
        Employee emp = findEmployeeById(id);
        if (emp != null) {
            System.out.println(PayrollCalculator.generateSalaryBreakdown(emp));
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }
    
    public void updateEmployee() {
        System.out.println("\n=== Update Employee ===");
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        
        Employee emp = findEmployeeById(id);
        if (emp == null) {
            System.out.println("Employee with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Current Employee Information:");
        System.out.println(emp);
        System.out.println("\nEnter new information (press Enter to keep current value):");
        
        System.out.print("Name [" + emp.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            emp.setName(name);
        }
        
        System.out.print("Department [" + emp.getDepartment() + "]: ");
        String department = scanner.nextLine().trim();
        if (!department.isEmpty()) {
            emp.setDepartment(department);
        }
        
        System.out.print("Base Salary [" + emp.getBaseSalary() + "]: ");
        String baseSalaryStr = scanner.nextLine().trim();
        if (!baseSalaryStr.isEmpty()) {
            try {
                emp.setBaseSalary(Double.parseDouble(baseSalaryStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid salary format. Keeping current value.");
            }
        }
        
        System.out.print("Bonus [" + emp.getBonus() + "]: ");
        String bonusStr = scanner.nextLine().trim();
        if (!bonusStr.isEmpty()) {
            try {
                emp.setBonus(Double.parseDouble(bonusStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid bonus format. Keeping current value.");
            }
        }
        
        System.out.print("Deductions [" + emp.getDeductions() + "]: ");
        String deductionsStr = scanner.nextLine().trim();
        if (!deductionsStr.isEmpty()) {
            try {
                emp.setDeductions(Double.parseDouble(deductionsStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid deductions format. Keeping current value.");
            }
        }
        
        saveEmployeesToFile();
        System.out.println("Employee updated successfully!");
    }
    
    public void deleteEmployee() {
        System.out.println("\n=== Delete Employee ===");
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        
        Employee emp = findEmployeeById(id);
        if (emp != null) {
            System.out.println("Employee to delete:");
            System.out.println(emp);
            System.out.print("Are you sure you want to delete this employee? (yes/no): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            
            if (confirmation.equals("yes") || confirmation.equals("y")) {
                employees.remove(emp);
                saveEmployeesToFile();
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }
    
    public void displaySalaryReport() {
        System.out.println("\n=== Salary Report for All Employees ===");
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        
        double totalGrossSalary = 0.0;
        double totalDeductions = 0.0;
        double totalNetSalary = 0.0;
        
        for (Employee emp : employees) {
            System.out.println(PayrollCalculator.generateSalaryBreakdown(emp));
            totalGrossSalary += PayrollCalculator.calculateGrossSalary(emp);
            totalDeductions += emp.getDeductions();
            totalNetSalary += PayrollCalculator.calculateNetSalary(emp);
        }
        
        System.out.println("\n========== Summary ==========");
        System.out.println(String.format("Total Employees:      %d", employees.size()));
        System.out.println(String.format("Total Gross Salary:   $%.2f", totalGrossSalary));
        System.out.println(String.format("Total Deductions:     $%.2f", totalDeductions));
        System.out.println(String.format("Total Net Salary:     $%.2f", totalNetSalary));
        System.out.println("============================\n");
    }
    
    private Employee findEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp.getEmployeeId() == id) {
                return emp;
            }
        }
        return null;
    }
    
    private int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }
    
    private double getDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    return 0.0;
                }
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }
    
    public void close() {
        scanner.close();
    }
}

