import java.io.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_NAME = "employees.txt";
    
    public static boolean saveEmployees(List<Employee> employees) {
        if (employees == null) {
            return false;
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees) {
                writer.write(emp.toFileString());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error saving employees to file: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Employee> loadEmployees() {
        List<Employee> employees = new ArrayList<>();
        File file = new File(FILE_NAME);
        
        if (!file.exists()) {
            return employees;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Employee emp = Employee.fromFileString(line);
                    if (emp != null) {
                        employees.add(emp);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading employees from file: " + e.getMessage());
        }
        
        return employees;
    }
    
    public static boolean appendEmployee(Employee employee) {
        if (employee == null) {
            return false;
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(employee.toFileString());
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Error appending employee to file: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean fileExists() {
        return new File(FILE_NAME).exists();
    }
}

