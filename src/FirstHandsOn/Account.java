package FirstHandsOn;

public class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        System.out.println("Account Created = " + this.accountNumber);
        System.out.println("Account balance is Rs. " + this.balance);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Account object distroyed");
    }

    static void main(String[] args) {
        Account account1 = new Account("4521542", 2511.00);
        Account account2 = new Account("4521543", 22211.00);
        //Reassigning a reference variable
        account1 = account2;
        System.gc();
    }
}
