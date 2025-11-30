public class PayrollCalculator {
    
    public static double calculateNetSalary(Employee employee) {
        if (employee == null) {
            return 0.0;
        }
        double netSalary = employee.getBaseSalary() + employee.getBonus() - employee.getDeductions();
        return Math.max(0.0, netSalary);
    }
    
    public static double calculateGrossSalary(Employee employee) {
        if (employee == null) {
            return 0.0;
        }
        return employee.getBaseSalary() + employee.getBonus();
    }
    
    public static double calculateDeductionsPercentage(Employee employee) {
        if (employee == null || employee.getBaseSalary() == 0) {
            return 0.0;
        }
        return (employee.getDeductions() / employee.getBaseSalary()) * 100;
    }
    
    public static String generateSalaryBreakdown(Employee employee) {
        if (employee == null) {
            return "Invalid employee data.";
        }
        
        double grossSalary = calculateGrossSalary(employee);
        double netSalary = calculateNetSalary(employee);
        double deductionsPercentage = calculateDeductionsPercentage(employee);
        
        StringBuilder breakdown = new StringBuilder();
        breakdown.append("\n========== Salary Breakdown ==========\n");
        breakdown.append(String.format("Employee: %s (ID: %d)\n", employee.getName(), employee.getEmployeeId()));
        breakdown.append(String.format("Department: %s\n", employee.getDepartment()));
        breakdown.append(String.format("Base Salary:     $%.2f\n", employee.getBaseSalary()));
        breakdown.append(String.format("Bonus:           $%.2f\n", employee.getBonus()));
        breakdown.append(String.format("Gross Salary:    $%.2f\n", grossSalary));
        breakdown.append(String.format("Deductions:      $%.2f (%.2f%%)\n", 
                          employee.getDeductions(), deductionsPercentage));
        breakdown.append(String.format("Net Salary:      $%.2f\n", netSalary));
        breakdown.append("=====================================\n");
        
        return breakdown.toString();
    }
}

