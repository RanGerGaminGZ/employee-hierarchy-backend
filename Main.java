package Office_Project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService(50); // fixed size array

        while (true) {
            System.out.println("\n====== Employee Payroll System (No Collections) ======");
            System.out.println("1. Add Manager");
            System.out.println("2. Add Developer");
            System.out.println("3. Display All Employees");
            System.out.println("4. Search Employee By ID");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                EmployeePOJO pojo = readCommonEmployeeData(sc);

                System.out.print("Enter Team Allowance: ");
                double teamAllowance = sc.nextDouble();

                Employee m = new Manager(pojo, teamAllowance);
                if (service.addEmployee(m)) System.out.println("Manager added!");
                else System.out.println("Storage full!");

            } else if (choice == 2) {
                EmployeePOJO pojo = readCommonEmployeeData(sc);

                System.out.print("Enter Overtime Hours: ");
                int hours = sc.nextInt();

                Employee d = new Developer(pojo, hours);
                if (service.addEmployee(d)) System.out.println("Developer added!");
                else System.out.println("Storage full!");

            } else if (choice == 3) {
                service.displayAll();

            } else if (choice == 4) {
                System.out.print("Enter ID to search: ");
                int id = sc.nextInt();
                Employee e = service.searchById(id);
                if (e == null) System.out.println("Employee not found!");
                else {
                    System.out.println("\n--- Found Employee ---");
                    e.printDetails();
                }

            } else if (choice == 5) {
                System.out.println("Bye!");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    private static EmployeePOJO readCommonEmployeeData(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        return new EmployeePOJO(id, name, dept, salary);
    }
}

