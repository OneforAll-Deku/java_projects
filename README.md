# Mini Payroll Management System

A Java-based payroll management system that handles employee records and calculates salaries with deductions and bonuses.

## Features

- **Employee Management**
  - Add new employees
  - View all employees
  - Search employees by ID
  - Update employee information
  - Delete employees

- **Payroll Calculation**
  - Calculate net salary (Base Salary + Bonus - Deductions)
  - Calculate gross salary (Base Salary + Bonus)
  - View detailed salary breakdown
  - Generate salary reports for all employees

- **Data Persistence**
  - Save employee records to file
  - Load employee records from file
  - Automatic data persistence

## Technologies Used

- **Core Java** - No external libraries
- **Object-Oriented Programming (OOP)**
  - Encapsulation (private fields, getters/setters)
  - Composition
  - Static methods for utility functions
- **File I/O** - Java core File I/O (FileReader, FileWriter, BufferedReader, BufferedWriter)

## Project Structure

```
MINI/
├── Employee.java          - Employee entity class
├── PayrollCalculator.java - Salary calculation logic
├── FileHandler.java       - File I/O operations
├── PayrollManager.java    - Main business logic and employee management
├── Main.java              - Entry point with menu interface
└── README.md              - Project documentation
```

## Classes Overview

### Employee
- Represents an employee with ID, name, department, base salary, bonus, and deductions
- Includes methods for file serialization/deserialization

### PayrollCalculator
- Static utility class for salary calculations
- Methods: calculateNetSalary(), calculateGrossSalary(), generateSalaryBreakdown()

### FileHandler
- Handles all file operations
- Saves/loads employee data to/from `employees.txt`
- Uses Java core File I/O classes

### PayrollManager
- Manages employee operations (CRUD)
- Integrates with FileHandler and PayrollCalculator
- Provides user interface methods

### Main
- Entry point of the application
- Provides menu-driven interface

## How to Compile and Run

### Compile all Java files:
```bash
javac *.java
```

### Run the application:
```bash
java Main
```

## Usage

1. **Add Employee**: Enter employee details including ID, name, department, base salary, bonus, and deductions.

2. **Display All Employees**: View all employee records in the system.

3. **Search Employee**: Find an employee by their ID.

4. **Update Employee**: Modify employee information. Press Enter to keep current values.

5. **Delete Employee**: Remove an employee from the system (with confirmation).

6. **Calculate Salary**: View detailed salary breakdown for a specific employee.

7. **Display Salary Report**: View salary breakdown for all employees with summary statistics.

8. **Exit**: Save all data and exit the application.

## Data Storage

Employee data is stored in `employees.txt` in the following format:
```
employeeId,name,department,baseSalary,bonus,deductions
```

Example:
```
101,John Doe,IT,50000.0,5000.0,2000.0
102,Jane Smith,HR,45000.0,3000.0,1500.0
```

## Salary Calculation Formula

- **Gross Salary** = Base Salary + Bonus
- **Net Salary** = Base Salary + Bonus - Deductions
- **Deductions Percentage** = (Deductions / Base Salary) × 100

## Notes

- Employee IDs must be unique
- Net salary cannot be negative (minimum is 0)
- All monetary values are stored as doubles
- Data is automatically saved after each add/update/delete operation

## Future Enhancements (Optional)

- Add date fields for hire date, pay period
- Implement tax calculations
- Add employee categories/types
- Export reports to different formats
- Add input validation and error handling improvements
- Implement search by name or department

