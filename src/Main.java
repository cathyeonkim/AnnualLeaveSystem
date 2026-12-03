import java.util.ArrayList;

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

        LeaveManager leaveManager = new LeaveManager();
        Employee employee1 = new Employee("E001", "치이카와", "디지털보안학과", "2학년", 10);
        Employee employee2 = new Employee("E002", "하치와레", "디지털보안학과", "2학년", 10);
        Employee employee3 = new Employee("E003", "우사기", "디짙털보안학과", "2학년", 10);

        leaveManager.addEmployee(employee1);
        leaveManager.addEmployee(employee2);
        leaveManager.addEmployee(employee3);

        System.out.println("직원 목록 조회");
        ArrayList<Employee> employees = leaveManager.getEmployees();



        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);
            System.out.println();
            System.out.println(emp.getEmployeeInfo());
            System.out.println(emp.getLeaveBalance().getLeaveInfo());
        }




    }


}