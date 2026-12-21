/*Encapsulation is a pillar of object oriented programming .
Encapsulation is a process of wrapping up the members  and methods inot a single unit called class.
It also enables the control over accessing the data from the outside of the class using getters and setters
 */
class BankAccount {
    // 1. Private data: Hidden from the outside world (Encapsulated)
    private double balance;

    // Constructor to set initial balance
    public BankAccount(double initialBalance) {
        if (initialBalance > 0) {
            this.balance = initialBalance;
        }
    }

    // 2. Getter method: Controlled way to VIEW the balance
    public double getBalance() {
        // Here you could add security checks (e.g., "Is the user logged in?")
        return balance;
    }

    // 3. Setter/Action method: Controlled way to MODIFY the balance safely
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount(500.0);

        //  If you try to do this, Java will block you because 'balance' is private:
        // myAccount.balance = 100000.0;

        // CORRECT WAY: Use the controlled methods
        System.out.println("Current Balance: $" + myAccount.getBalance()); // Safe view

        myAccount.deposit(200.0); // Safe update
        System.out.println("New Balance: $" + myAccount.getBalance());
    }
}
