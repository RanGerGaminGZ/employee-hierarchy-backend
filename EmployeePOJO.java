package Office_Project;
public class EmployeePOJO {
    private int id;
    private String name;
    private String dept;
    private double basicSalary;

    public EmployeePOJO() { }

    public EmployeePOJO(int id, String name, String dept, double basicSalary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.basicSalary = basicSalary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }

    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }
}

