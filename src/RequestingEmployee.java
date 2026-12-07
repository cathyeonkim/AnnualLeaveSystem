public class RequestingEmployee {
    private Employee employee;

    public RequestingEmployee(Employee employee) {
        this.employee = employee;

    }

    public boolean requestLeave(LeaveManager leaveManager, LeaveRequest request) {
        if (leaveManager == null || request == null || this.employee == null) {
            return false;

        }

        return leaveManager.requestLeave(request);
    }

}
