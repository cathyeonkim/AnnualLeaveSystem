public class Main {

    static void main() {
        Employee employee = new Employee("2025011893", "김서연", "디지털보안학과", "2학년", 10);

        System.out.println(employee.getEmployeeInfo());
        System.out.println(employee.getLeaveBalance().getLeaveInfo());

        LeaveRequest leaveRequest = new LeaveRequest("2025011893", "0000000000", 20261201, 20261203, 3, "개인 여행 및 휴식");

        System.out.println("초기상태: " + leaveRequest.getStatus());
        System.out.println("승인결과: " + leaveRequest.approve());
        System.out.println("승인 후 상태: " + leaveRequest.getStatus());
        System.out.println("중복 승인결과: " + leaveRequest.approve());
        System.out.println("승인 후 반려시도결과: " + leaveRequest.reject());
        System.out.println("최종 상태: " + leaveRequest.getStatus());
    }

}