package FourthAssignment;

public class Address {
    String city;

    Address(String city){
        this.city = city;
    }
}

class Employee {
    int id;
    String name;
    Address address;

    Employee(int id, String name, Address address){
        this.id = id;
        this.name = name;
        this.address = address;
    }

    Employee (Employee employee){
        this.id = employee.id;
        this.name = employee.name;
        this.address = employee.address; //shallow copy
        //this.address = new Address(employee.address.city); //deep copy
    }

    static void main(String[] args) {
        Address address=new Address("Rameshwaram");

        Employee employee01 = new Employee(001,"Rajiv", address);
       Employee employee02 = new Employee(employee01);

        System.out.println("Before :\n Emp1 address :"+employee01.address.city+" Emp2 address :"+employee02.address.city);

        employee02.address.city="Belur";

        System.out.println("Before :\n Emp1 address :"+employee01.address.city+" Emp2 address :"+employee02.address.city);
    }
}

