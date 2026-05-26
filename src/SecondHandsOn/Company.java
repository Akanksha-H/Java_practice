package SecondHandsOn;

public class Company {
    String name;
    public static String companyRef;

    Company(String name){
        this.name = name;
        System.out.println("This is a company = " + name);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Company object distroyed");
    }

    static void main(String[] args) {
        Company company1 = new Company("Mahindra");
        companyRef = company1.toString();//returns a String object

        //Nulling a Reference variable
        company1 = null;
        System.gc();
    }
}
