package Office_Project;

public class EmployeeService {
    private Employee[] employees;
    private int count;

    public EmployeeService(int maxSize) {
        employees = new Employee[maxSize];
        count = 0;
    }

    public boolean addEmployee(Employee e) {
        if (count >= employees.length) {
            return false; // full
        }
        employees[count] = e;
        count++;
        return true;
    }

    public void displayAll() {
        if (count == 0) {
            System.out.println("No employees found.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Employee " + (i + 1) + " ---");
            employees[i].printDetails();
        }
    }

    public Employee searchById(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getId() == id) {
                return employees[i];
            }
        }
        return null;
    }
}

