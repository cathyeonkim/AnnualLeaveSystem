public class Employee {
    private String employeeId;
    private String name;
    private String department;
    private String position;
    private LeaveBalance leaveBalance;

    public Employee(String employeeId, String name, String department, String position, LeaveBalance leaveBalance) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.position = position;
        this.leaveBalance = leaveBalance;

    }
    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getEmployeeInfo() {
        return "사번: " + getEmployeeId() + "이름: " + getName() + "부서: " + department + "직급: " + position;

    }


}



