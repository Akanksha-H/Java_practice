package Practice;

class College{
    String collegeName;
    College(String collegeName){
        this.collegeName = collegeName;
    }
}
public class Employee {
    String name;
    College college;
    Employee(String name, College college){
        this.name = name;
        this.college = college;
    }

    Employee(Employee employee){
        this.name = employee.name;
       // this.college = employee.college;
        this.college = new College(employee.college.collegeName);
    }

    static void main(String[] args) {
        College college1 = new College("LPU");
        Employee employee = new Employee("Rajesh", college1);

        Employee employee1 = new Employee(employee);

        System.out.println("Before:");
        System.out.println("Emp college: " + employee.college.collegeName);
        System.out.println("Emp1 college: " + employee1.college.collegeName);


        employee1.college.collegeName = "RTU";

        System.out.println("\nAfter:");
        System.out.println("Emp college: " + employee.college.collegeName);
        System.out.println("Emp1 college: " + employee1.college.collegeName);
    }

}
