package maven_jdbc_project1;

import java.sql.SQLException;
import java.util.ArrayList;

public class MainApp {

    public static void main(String[] args) throws SQLException {

        System.out.println("hello maven");

        ArrayList<Employee> empList = new ArrayList<>();

        empList.add(new Employee(1, "Naman", "Developer", 55000));
        empList.add(new Employee(2, "Rahul", "Tester", 40000));
        empList.add(new Employee(3, "Aman", "Developer", 75000));
        empList.add(new Employee(4, "Priya", "Tester", 35000));
        empList.add(new Employee(5, "Sneha", "Developer", 90000));
        empList.add(new Employee(6, "Rohit", "Tester", 28000));
        empList.add(new Employee(7, "Karan", "Developer", 65000));
        empList.add(new Employee(8, "Pooja", "Tester", 50000));
        empList.add(new Employee(9, "Vikas", "Developer", 100000));
        empList.add(new Employee(10, "Neha", "Tester", 15000));

        EmployeeOp op = new EmployeeOp();

//        for (Employee e : empList) {
//            op.insertEmployee(e.getId(), e.getName(), e.getRole(), e.getSalary());
//        }
        
        op.selectAllEmployee();
        
    }
}
