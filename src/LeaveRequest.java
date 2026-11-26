public class LeaveRequest {
    private String requestId;
    private String employeeId;
    private int startDate;
    private int endDate;
    private int leaveDays;
    private String reason;
    private String status;

    public LeaveRequest(String requestId, String employeeId, int startDate, int endDate, int leaveDays, String reason) {
        this.requestId = requestId;
        this.employeeId = employeeId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.leaveDays = leaveDays;
        this.reason = reason;
        this.status = "PENDING";
    }

    public boolean approve() {
        if (!"PENDING".equals(this.status)) {
            return false;
        }
        this.status = "APPROVED";
        return true;

    }

    public boolean reject() {
        if (!"PENDING".equals(this.status)) {
            return false;
        }
        this.status = "REJECTED";
        return true;

    }

    public String getStatus() {
        return this.status;

    }

    public String getRequestId() {
        return requestId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public int getStartDate() {
        return startDate;
    }

    public int getEndDate() {
        return endDate;
    }

    public int getLeaveDays() {
        return leaveDays;
    }

    public String getReason() {
        return reason;
    }

    public String getRequestInfo() {
        return "직원: " + employeeId + "기간: " + startDate + "~" + endDate + "신청일수: " + leaveDays + "사유: " + reason + "상태: " + status;

    }
}
