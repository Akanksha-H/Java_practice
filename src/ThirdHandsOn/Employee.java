package ThirdHandsOn;

public class Employee {
    public Employee teacher;

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Employee object distroyed");
    }

    static void main(String[] args) {
        Employee employee1 = new Employee();
        Employee employee2 = new Employee();
        Employee employee3 = new Employee();

        //Island of Isolation
        employee1.teacher = employee2;
        employee2.teacher = employee3;
        employee3.teacher = employee1;

        employee2 = null;
        employee3 = null;
        employee1 = null;

        System.gc();
    }
}
