import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("1. Register\n2. Login\n3. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Username: ");
                String user = sc.next();
                System.out.print("Password: ");
                String pass = sc.next();
                if (bank.register(user, pass)) System.out.println("Registered successfully.");
                else System.out.println("User already exists.");
            } else if (choice == 2) {
                System.out.print("Username: ");
                String user = sc.next();
                System.out.print("Password: ");
                String pass = sc.next();

                User u = bank.login(user, pass);
                if (u != null) {
                    System.out.println("Welcome " + u.getUsername());
                    boolean loggedIn = true;

                    while (loggedIn) {
                        System.out.println("1. Check Balance\n2. Deposit\n3. Withdraw\n4. Transfer\n5. Transactions\n6. Logout");
                        int opt = sc.nextInt();

                        switch (opt) {
                            case 1:
                                System.out.println("Balance: " + u.getAccount().getBalance());
                                break;
                            case 2:
                                System.out.print("Amount: ");
                                u.getAccount().deposit(sc.nextDouble());
                                break;
                            case 3:
                                System.out.print("Amount: ");
                                if (!u.getAccount().withdraw(sc.nextDouble()))
                                    System.out.println("Insufficient balance");
                                break;
                            case 4:
                                System.out.print("Enter receiver username: ");
                                String recv = sc.next();
                                User r = bank.login(recv, ""); // Just getting user (not real login)
                                if (r != null && !r.getUsername().equals(u.getUsername())) {
                                    System.out.print("Amount: ");
                                    u.getAccount().transfer(r.getAccount(), sc.nextDouble());
                                } else System.out.println("Invalid receiver.");
                                break;
                            case 5:
                                u.getAccount().printTransactions();
                                break;
                            case 6:
                                loggedIn = false;
                                break;
                        }
                    }
                } else {
                    System.out.println("Invalid credentials");
                }
            } else break;
        }
        sc.close();
    }
}