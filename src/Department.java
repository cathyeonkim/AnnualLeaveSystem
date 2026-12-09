import java.util.ArrayList;

public class Department {
    private String departmentName;
    private ArrayList<Employee> employees;


    public Department(String departmentName) {

        this.departmentName = departmentName;
        this.employees = new ArrayList<>();


    }

    public void addEmployee(Employee employee) {
        employees.add(employee);

    }

    public String getDepartmentName() {
        return departmentName;


    }

    public ArrayList<Employee> getEmployees() {
        return employees;


    }
}