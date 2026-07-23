package EMS;

public class Manager extends Employee{

    Manager(String name, String id, double baseSalary)throws InvalidSalaryException{
        super(name, id, baseSalary);
    }
    double calculateSalary(){
        return baseSalary+ 20000;
    }
}
