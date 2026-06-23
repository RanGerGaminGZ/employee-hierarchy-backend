package Office_Project;

public class Manager extends Employee {
    private double teamAllowance; // extra field (role-specific)

    public Manager(EmployeePOJO data, double teamAllowance) {
        super(data);
        this.teamAllowance = teamAllowance;
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public double calculateTotalSalary() 
    {
        // Example: Manager = basic + teamAllowance + 30% bonus
        double bonus = data.getBasicSalary() * 0.30;
        return data.getBasicSalary() + teamAllowance + bonus;
    }
}
