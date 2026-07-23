package EMS;

import java.util.ArrayList;

public class Company {
    ArrayList<Employee> employees;

    Company(){
        employees = new ArrayList<Employee>();
    }

    void addEmployee(Employee e){
        employees.add(e);
    }

    double totalPayroll(){
        double total = 0;
        for(Employee e : employees){
            total = total + e.calculateSalary();
        }
        return total;
    }
}
