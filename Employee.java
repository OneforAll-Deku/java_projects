public class Employee {
    private int employeeId;
    private String name;
    private String department;
    private double baseSalary;
    private double bonus;
    private double deductions;
    
    public Employee() {
    }
    
    public Employee(int employeeId, String name, String department, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.baseSalary = baseSalary;
        this.bonus = 0.0;
        this.deductions = 0.0;
    }
    
    public int getEmployeeId() {
        return employeeId;
    }
    
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public double getBaseSalary() {
        return baseSalary;
    }
    
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    
    public double getBonus() {
        return bonus;
    }
    
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    
    public double getDeductions() {
        return deductions;
    }
    
    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }
    
    public String toFileString() {
        return employeeId + "," + name + "," + department + "," + 
               baseSalary + "," + bonus + "," + deductions;
    }
    
    public static Employee fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 6) {
            return null;
        }
        try {
            Employee emp = new Employee();
            emp.setEmployeeId(Integer.parseInt(parts[0].trim()));
            emp.setName(parts[1].trim());
            emp.setDepartment(parts[2].trim());
            emp.setBaseSalary(Double.parseDouble(parts[3].trim()));
            emp.setBonus(Double.parseDouble(parts[4].trim()));
            emp.setDeductions(Double.parseDouble(parts[5].trim()));
            return emp;
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    @Override
    public String toString() {
        return String.format("Employee ID: %d | Name: %s | Department: %s | " +
                           "Base Salary: %.2f | Bonus: %.2f | Deductions: %.2f",
                           employeeId, name, department, baseSalary, bonus, deductions);
    }
}

