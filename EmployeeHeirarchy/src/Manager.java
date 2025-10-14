import java.util.ArrayList;

public class Manager extends Employee{
    private ArrayList<Employee> employees;

    public void addEmployee(Employee emp) {
        employees.add(emp);
    }
    public String getInfo() {
        String managerDetails = super.getInfo();
        String employeeDetails = "";
        for (Employee emp : employees) {
            employeeDetails += emp.getInfo() + "\n";
        }
        return managerDetails + employeeDetails;
    }
    public Manager(String name, String jobTitle ) {
        super(name, jobTitle);
        employees = new ArrayList<>();
    }
}
