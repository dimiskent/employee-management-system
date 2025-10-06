import java.util.ArrayList;
import java.util.List;

public class Company {
    private final List<Employee> employees = new ArrayList<>();
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    public void getEmployees() {
        for(Employee employee : employees) {
            String type = (isManager(employee)) ? "Manager" : "Developer";
            System.out.printf("%s: %s\n", employee.getName(), type);
        }
    }
    public void getManagers() {
        for(Employee employee : employees) {
            if(isManager(employee))
                System.out.println(employee.getName());
        }
    }
    private boolean isManager(Employee employee) {
        return employee instanceof Manager;
    }
    public void giveRaises(int devPercent, int managerPercent) {
        for(Employee employee : employees) {
            int percentage = isManager(employee) ? managerPercent : devPercent;
            employee.giveRaise(percentage);
        }
    }
    public void printPayroll() {
        double sum = 0;
        for (Employee employee : employees) {
            double payroll = employee.getPayroll();
            System.out.printf("Salary of %s: %.2f\n", employee.getName(), payroll);
            sum += payroll;
        }
        System.out.println("TOTAL PAYROLL: " + sum);
    }
}
