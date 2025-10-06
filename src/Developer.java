public class Developer extends Employee {
    public Developer(String name, double salary) {
        super(name, salary);
    }
    public void giveRaise(int percentage) {
        salary += ((double)percentage/100) * salary;
    }
    public double getPayroll() {
        return salary;
    }
    public String getName() {
        return name;
    }
}
