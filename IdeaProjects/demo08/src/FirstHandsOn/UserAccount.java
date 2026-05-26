package FirstHandsOn;

public class UserAccount {
    private String username;
    private String email;

    public void setEmail(String email) {this.email = email;}

    public String getEmail() {return email;}

    public String getUsername() {return username;}

    public void setUsername(String username) {this.username = username;}

   public void formatUsername() {
        try {
            String currentUsername = getUsername();
            String email = getEmail();

            String newUsername = currentUsername.trim().toUpperCase().replace(' ', '_');
            System.out.println("This is replced user name " + newUsername);

            String newEmail = email.trim().toUpperCase().replace(' ', '_');
            System.out.println("This is replced email " + newEmail);

        } catch (NullPointerException e) {
            System.out.println("Error: The username variable is null.");
        } finally {
            System.out.println("Username processing completed.");
        }
    }

    static void main(String[] args) {
        UserAccount userAccount = new UserAccount();
        userAccount.setUsername(" Java world ");

       // userAccount.setUsername(null);// To check NullPointerException

        userAccount.setEmail(" java @gmail.com ");
        userAccount.formatUsername();
    }
}
