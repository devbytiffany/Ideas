package EMS;

public class MainEMS {
    public static void main(String [] args){
        Company company = new Company();

        try{
            Manager manager = new Manager ("Alice", "101", 50000);
            Developer developer = new Developer("Bob", "102", 40000, 4);

            company.addEmployee(manager);
            company.addEmployee(developer);

            manager.display();
            developer.display();

            System.out.println("Total Paytoll: " + company.totalPayroll());
            Developer invalidDeveloper = new Developer ("John", "103", -5000, 2);
            company.addEmployee(invalidDeveloper);
        } catch(InvalidSalaryException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
