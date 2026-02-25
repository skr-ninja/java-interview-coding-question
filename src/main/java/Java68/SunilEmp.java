package Java68;

public class SunilEmp {
    private String name;
    private double salary;

    public SunilEmp(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {


        return """
                           {
                           "Name": %s,
                           "Salary": %.2f
                           }
                         """.formatted(name, salary);
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
