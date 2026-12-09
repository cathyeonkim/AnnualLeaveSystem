import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LeaveManager leaveManager = new LeaveManager();

        // 회사 및 부서 생성 후 연결
        Company company = new Company("Company");
        Department dept1 = new Department("A");
        Department dept2 = new Department("B");
        company.addDepartment(dept1);
        company.addDepartment(dept2);


        Employee employee1 = new Employee("1", "치이카와", "A", "사원", 10);
        Employee employee2 = new Employee("2", "하치와레", "A", "팀장", 10);
        Employee employee3 = new Employee("3", "우사기", "B", "사원", 10);

        leaveManager.addEmployee(employee1);
        leaveManager.addEmployee(employee2);
        leaveManager.addEmployee(employee3);

        dept1.addEmployee(employee1);
        dept1.addEmployee(employee2);
        dept2.addEmployee(employee3);

        int menu;

        while (true) {
            System.out.println();
            System.out.println("회사 연차관리 시스템");
            System.out.println("1. 직원 목록 조회");
            System.out.println("2. 잔여 연차 조회");
            System.out.println("3. 연차 신청");
            System.out.println("4. 연차 신청 목록 조회");
            System.out.println("5. 연차승인");
            System.out.println("6. 연차반려");



            System.out.print("메뉴 번호를 입력하세요: ");

            menu = scanner.nextInt();
            System.out.println();

            // 1. 직원 목록 조회
            if (menu == 1) {
                System.out.println("직원 목록");
                ArrayList<Employee> employees = leaveManager.getEmployees();
                for (int i = 0; i < employees.size(); i++) {
                    Employee emp = employees.get(i);
                    System.out.println();
                    System.out.println(emp.getEmployeeInfo());
                }


            }
            // 2. 잔여 연차 조회
            else if (menu == 2) {
                System.out.print("조회할 사번: ");
                String employeeId = scanner.next();

                Employee emp = leaveManager.findEmployee(employeeId);
                System.out.println();
                if (emp != null) {
                    System.out.println(emp.getLeaveBalance().getLeaveInfo());
                }
                else {
                    System.out.println("해당 사번의 직원을 찾을 수 없습니다.");
                }


            }
            // 3. 연차 신청
            else if (menu == 3) {
                System.out.print("신청 번호: ");
                String requestId = scanner.next();
                System.out.print("사번: ");
                String employeeId = scanner.next();
                System.out.print("시작일: ");
                int startDate = scanner.nextInt();
                System.out.print("종료일: ");
                int endDate = scanner.nextInt();
                System.out.print("신청 일수: ");
                int leaveDays = scanner.nextInt();
                System.out.print("신청 사유: ");
                String reason = scanner.next();

                Employee applicant = leaveManager.findEmployee(employeeId);
                RequestingEmployee requestingEmployee = new RequestingEmployee(applicant);
                LeaveRequest request = new LeaveRequest(requestId, employeeId, startDate, endDate, leaveDays, reason);

                boolean result = requestingEmployee.requestLeave(leaveManager, request);
                System.out.println();
                if (result) {
                    System.out.println("연차 신청이 완료되었습니다.");
                }
                else {
                    System.out.println("연차 신청에 실패했습니다.");
                }


            }
            // 4. 연차 신청 목록 조회
            else if (menu == 4) {
                System.out.println("연차 신청 목록");
                ArrayList<LeaveRequest> requests = leaveManager.getLeaveRequests();
                for (int i = 0; i < requests.size(); i++) {
                    System.out.println();
                    System.out.println(requests.get(i).getRequestInfo());
                }

            }
            // 5. 연차 승인

            else if (menu == 5) {
                System.out.print("승인 직원 사번: ");
                String approverId = scanner.next();

                System.out.print("승인할 신청 번호: ");
                String requestId = scanner.next();

                Employee approverEmp = leaveManager.findEmployee(approverId);
                ApprovingEmployee approvingEmployee = new ApprovingEmployee(approverEmp);

                boolean result = approvingEmployee.approveRequest(leaveManager, requestId);
                System.out.println();
                if (result) {
                    System.out.println("연차 승인이 완료되었습니다.");


                }
                else {
                    System.out.println("연차 승인에 실패했습니다.");



                }



            }

            // 6. 연차 반려
            else if (menu == 6) {
                System.out.print("반려 직원 사번: ");
                String approverId = scanner.next();

                System.out.print("반려할 신청 번호: ");
                String requestId = scanner.next();


                Employee approverEmp = leaveManager.findEmployee(approverId);
                ApprovingEmployee approvingEmployee = new ApprovingEmployee(approverEmp);

                boolean result = approvingEmployee.rejectRequest(leaveManager, requestId);
                System.out.println();
                if (result) {
                    System.out.println("연차 반려가 완료되었습니다.");

                }
                else {
                    System.out.println("연차 반려에 실패했습니다.");


                }



            }

            // 프로그램 종료
            else {
                System.out.println("프로그램 종료");
                break;
            }

        }

        scanner.close();
    }
}
