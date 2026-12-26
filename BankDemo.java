import java.util.Scanner;

// Custom Exception
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
// Bank Class
class Bank {
    private String name;
    private long accno;
    private char type;
    private double bal;

    // Constructor
    Bank(String n, long accnumber, char t, double b) {
        name = n;
        accno = accnumber;
        type = t;
        bal = b;
    }
    // Deposit Method
    public void deposit(double amt) {
        if (amt > 0) {
            bal += amt;
            System.out.println("Amount Deposited: Rs. " + amt);
        } else {
            System.out.println("Invalid Amount!");
        }
    }
    // Withdraw Method with Exception
    public void withdraw(double amt) throws InsufficientFundsException {
        if (amt <= 0) {
            System.out.println("Invalid Amount!");
        } else if (amt <= bal) {
            bal -= amt;
            System.out.println("Amount Withdrawn: Rs. " + amt);
        } else {
            throw new InsufficientFundsException("Insufficient Balance!");
        }
    }
    // Display Method
    public void display() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accno);
        System.out.println("Account Type: " + type);
        System.out.println("Balance: Rs. " + bal);
    }
}
// Main Class
public class BankDemo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long accno = sc.nextLong();

        System.out.print("Enter Account Type (S/C): ");
        char type = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        Bank b = new Bank(name, accno, type, bal);
        int choice;
        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    b.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    try {
                        b.withdraw(wd);
                    } catch (InsufficientFundsException e) {
                        System.out.println("Exception: " + e.getMessage());
                    }
                    break;
                case 3:
                    b.display();
                    break;
                case 4:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 4);
        sc.close();
    }
}
