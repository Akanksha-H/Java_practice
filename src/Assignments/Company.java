package Assignments;

public class Company {
    Manager manager;
    @Override
    protected void finalize() {
        System.out.println("Company object distroyed");
    }
}

class Manager {
    Company company;
    @Override
    protected void finalize() {
        System.out.println("Manager object distroyed");
    }
}

class Employee {
    @Override
    protected void finalize() throws Throwable {System.out.println("Employee object distroyed");}

    static void main(String[] args) {
        Company google = new Company();
        Manager sundar = new Manager();

        // Step 2: Connect them (Circular Reference)
        google.manager = sundar;
        sundar.company = google;

        // Step 3: Remove external references
        google = null;
        sundar = null;

        // At this point, the two objects form an 'Island of Isolation'
        System.gc();
    }
}

