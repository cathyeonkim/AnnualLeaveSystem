public class Main {

    static void main() {
        Employee employee = new Employee("2025011893", "김서연", "디지털보안학과", "2학년", 10);

        System.out.println(employee.getEmployeeInfo());
        System.out.println(employee.getLeaveBalance().getLeaveInfo());
    }

}