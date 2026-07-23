package EMS;

public class Developer extends Employee {
    int numberOfProjects;

    Developer(String name, String id, double baseSalary, int numberOfProjects) throws InvalidSalaryException{
        super(name, id, baseSalary);
        this.numberOfProjects= numberOfProjects;
    }

    double calculateSalary(){
        return baseSalary + (numberOfProjects * 5000);
    }
}
