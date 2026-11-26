import java.util.ArrayList;

public class LeaveManager {
    ArrayList<Employee> employees;
    ArrayList<LeaveRequest> leaveRequests;

    public LeaveManager() {
        this.employees = new ArrayList<>();
        this.leaveRequests = new ArrayList<>();
    }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    public Employee findEmployee(String employeeId) {
        for (int i = 0; i < employees.size(); i++) {
            Employee employee = employees.get(i);
            if( employeeId.equals(employee.getEmployeeId())) {
                return employee;
            }
            return null;

        }

        return null;

    }
    public boolean requestLeave(LeaveRequest request) {

    }
    public boolean approveRequest(String requestId) {

    }
    public boolean rejectRequest(String requestId) {

    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public void setLeaveRequests(ArrayList<LeaveRequest> leaveRequests) {
        this.leaveRequests = leaveRequests;


    }

}
