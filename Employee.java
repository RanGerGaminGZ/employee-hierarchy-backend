package Office_Project;

public abstract class Employee {
    protected EmployeePOJO data;

    public Employee(EmployeePOJO data) {
        this.data = data;
    }

    public int getId() {
        return data.getId();
    }

    public String getRole() {
        return "Employee";
    }

    // Every child will implement its salary rule
    public abstract double calculateTotalSalary();

    public void printDetails() {
        System.out.println("ID: " + data.getId());
        System.out.println("Name: " + data.getName());
        System.out.println("Dept: " + data.getDept());
        System.out.println("Role: " + getRole());
        System.out.println("Basic Salary: " + data.getBasicSalary());
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}

