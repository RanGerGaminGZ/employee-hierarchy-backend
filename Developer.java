package Office_Project;

public class Developer extends Employee {
    private int overtimeHours;

    public Developer(EmployeePOJO data, int overtimeHours) {
        super(data);
        this.overtimeHours = overtimeHours;
    }

    @Override
    public String getRole() {
        return "Developer";
    }

    @Override
    public double calculateTotalSalary() {
        // Example: Developer = basic + (overtimeHours * 200) + 20% bonus
        double overtimePay = overtimeHours * 200.0;
        double bonus = data.getBasicSalary() * 0.20;
        return data.getBasicSalary() + overtimePay + bonus;
    }
}

