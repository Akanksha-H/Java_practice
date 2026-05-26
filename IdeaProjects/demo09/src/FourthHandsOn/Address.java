package FourthHandsOn;

public class Address {
    String city;
    Address (String city){
        this.city = city;
    }
}

class Employee {
    String name;
    Address address;

    Employee(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    Employee(Employee employee) {
        this.name = employee.name;
        //this.address = employee.address; //shallow copy
        this.address = new Address(employee.address.city); //deep copy
    }
}

class ShallowDeep{
    public static void main(String[] args) {
        Address address=new Address("Bengluru");

         Employee employee01 = new Employee("Rahul", address);
         Employee employee02 = new Employee(employee01);

        System.out.println("Before :\n Emp1 address :"+employee01.address.city+" Emp2 address :"+employee02.address.city);

        employee02.address.city="Chennai";

        System.out.println("Before :\n Emp1 address :"+employee01.address.city+" Emp2 address :"+employee02.address.city);
    }
}
