import java.util.Scanner;

class employee {
    String name;
    int employeeId;
    int salary;
    employee(String name, int employeeId, int salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}

class Manager extends employee {
    int bonus;
    Manager(String name, int employeeId, int salary, int bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    int calculateTotalSalary() {
        return salary + bonus;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int employeeId = sc.nextInt();
        int salary = sc.nextInt();
        int bonus = sc.nextInt();

        Manager m= new Manager(name, employeeId, salary, bonus);
        m.displayDetails();

        sc.close();
    }
}
