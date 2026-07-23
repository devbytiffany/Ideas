package EMS;

public abstract class Employee{
    String name;
    String id;
    double baseSalary;

    Employee(String name, String id, double baseSalary) throws InvalidSalaryException{
        if (baseSalary < 0){
            throw new InvalidSalaryException("Salary cannot be a negative!");
        }
        this.name = name;
        this.id=id;
        this.baseSalary= baseSalary;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println(name + "'s Salary is "+ calculateSalary());
    }
}
