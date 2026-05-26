package Assignments;

class Island {
    static void main(String[] args) {
        Company company1 = new Company();
        Manager manager1 = new Manager();

        company1.manager = manager1;
        manager1.company = company1;

        manager1 = null;
        company1 = null;

        System.gc();
    }
}
