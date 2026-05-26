package FirstAssignment;

public class Account {

    private String username;
    private String password;

    Account(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {return username;}

    public String getPassword() {return password;}

    void processUsername() {
        try {
            System.out.println("\nThis is trim-------------");
            System.out.println(getUsername().trim());
            System.out.println(getPassword().trim());

            System.out.println("\nThis is replace-----------");
            System.out.println(getUsername().replace(' ', '_'));
            System.out.println(getPassword().replace(' ', '_'));

            System.out.println("\nThis is lowercase-------------------");
            System.out.println(getUsername().toLowerCase());
            System.out.println(getPassword().toLowerCase());

        } catch (NullPointerException e) {
            System.out.println("Error: The username variable is null.");
        } catch (Exception e) {
            System.out.println("Error: An unexpected error occurred.");
        } finally {
            System.out.println("Username processing completed.");
        }
    }
}

class Main {
    static void main(String[] args) {
        Account account = new Account(" Programer ", " PROGrammer is here ");
        System.out.println("THis is original input" + "\n Username = " + account.getUsername() + "\n Password " + account.getPassword());
        account.processUsername();

        Account account2 = new Account(null, null); //To test NullPointerException
        account2.processUsername();
    }
}
