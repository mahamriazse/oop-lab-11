import java.util.Scanner;
class Login<T,U>{
    private T username;
    private U password;

    public Login(T username, U password) {
        this.username = username;
        this.password = password;
    }
    public boolean check(T inputUser, U inputPass) {
        return username.equals(inputUser) && password.equals(inputPass);
    }
}
public class task3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Pre-stored credentials
        Login<String, String> system = new Login<>("maham", "1234");

        // User input
        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        // Check login
        if (system.check(user, pass)) {
            System.out.println("Login successful");
        } else {
            System.out.println("Invalid credentials");
            System.exit(0); // terminate program
        }}
}
