public class ApprovingEmployee {
    private Employee employee;

    public ApprovingEmployee(Employee employee) {
        this.employee = employee;

    }

    public boolean approveRequest(LeaveManager leaveManager, String requestId) {
        if (leaveManager == null || requestId == null || requestId.equals("")) {
            return false;

        }
        return leaveManager.approveRequest(requestId);


    }

    public boolean rejectRequest(LeaveManager leaveManager, String requestId) {
        if (leaveManager == null || requestId == null || requestId.equals("")) {

            return false;
        }


        return leaveManager.rejectRequest(requestId);





    }
}
