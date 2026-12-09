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

        }

        return null;

    }
    public boolean requestLeave(LeaveRequest request) {
        Employee employee = findEmployee(request.getEmployeeId());
        if (employee == null) {
            return false;
        }
        int requestLeaveCount = 0;

        for (LeaveRequest leaveRequest : leaveRequests) {
            if (leaveRequest.getEmployeeId().equals(request.getEmployeeId())) {
                requestLeaveCount += request.getLeaveDays();

            }
        }
        int availableLeaveCount = employee.getLeaveBalance().getRemainingLeave() - requestLeaveCount;
        if (request.getLeaveDays() > availableLeaveCount) {
            return false;

        }
        leaveRequests.add(request);
        return true;
    }

    public boolean approveRequest(String requestId) {
        LeaveRequest leaveRequest = findLeaveRequest(requestId);
        if (leaveRequest == null) {
            return false;

        }

        Employee employee = findEmployee(leaveRequest.getEmployeeId());
        if (employee == null) {
            return false;
        }

        int resultCode = employee.getLeaveBalance().useLeave(leaveRequest.getLeaveDays());
        if (resultCode == -9) {
            return false;

        }

        boolean isApprove = leaveRequest.approve();
        if(!isApprove) {
            return false;

        }

        return true;
    }

    public boolean rejectRequest(String requestId) {
        LeaveRequest leaveRequest = findLeaveRequest(requestId);
        if (leaveRequest == null) {

            return false;
        }

        boolean isReject = leaveRequest.reject();
        if(!isReject) {
            return false;

        }

        return true;
    }

    private LeaveRequest findLeaveRequest(String requestId) {
        for (LeaveRequest leaveRequest : leaveRequests) {
            if (leaveRequest.getRequestId().equals(requestId)) {
                return leaveRequest;
            }

        }
        return null;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public void setLeaveRequests(ArrayList<LeaveRequest> leaveRequests) {
        this.leaveRequests = leaveRequests;


    }

    public ArrayList<LeaveRequest> getLeaveRequests() {
        return leaveRequests;
    }

}
