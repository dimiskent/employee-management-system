public class Main {
    public static void main(String[] args) {
        Company company = new Company();
        company.addEmployee(new Manager("Alex", 6500));
        company.addEmployee(new Manager("Daniel", 6500));
        company.addEmployee(new Manager("Kevin", 6500));
        company.addEmployee(new Manager("Nico", 6500));
        company.addEmployee(new Developer("David", 5000));
        company.addEmployee(new Developer("Joe", 5000));
        company.addEmployee(new Developer("Michael", 5000));
        company.addEmployee(new Developer("Bob", 5000));

        System.out.println("ALL EMPLOYEES");
        company.getEmployees();

        System.out.println("MANAGERS ONLY");
        company.getManagers();

        company.giveRaises(20, 10);
        company.printPayroll();
    }
}