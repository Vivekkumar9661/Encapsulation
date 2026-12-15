
public class Employee {

    private String name;
    private int employeeId;
    private double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setname(String name) {
        this.name = name;

    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid Salary");
        }
    }

    public static void main(String[] args) {
        Employee E1 = new Employee("vivek", 101, 35000);

        System.out.println("Name:- " + E1.getName());
        System.out.println("Employee Id:- " + E1.getEmployeeId());
        System.out.println("Salary:- " + E1.getSalary());

    }

}
