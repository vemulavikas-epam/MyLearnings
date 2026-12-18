/*
 Real-World Example: Bank Withdrawal with Custom Exception
Let's use our banking scenario. If a user tries to withdraw more money than their balance, we want to throw a custom InsufficientBalanceException.
 */

// 1. CREATING A CUSTOM EXCEPTION CLASS
class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {
        super(message); // Passes the error message up to Java's RuntimeException
    }
}

// 2. USING THE CUSTOM EXCEPTION IN AN APPLICATION
class BankAccount {
    private double balance = 500.0;

    public void withdraw(double amount) {
        if (amount > balance) {
            // Throwing our custom exception explicitly!
            throw new InsufficientBalanceException("Withdrawal failed! Requested $" + amount + ", but balance is only $" + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: $" + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // 3. TRY-CATCH BLOCK TO HANDLE THE EXCEPTION
        try {
            System.out.println("Attempting to withdraw $200...");
            account.withdraw(200.0); // Works fine

            System.out.println("\nAttempting to withdraw $1000...");
            account.withdraw(1000.0); // Throws InsufficientBalanceException!

        } catch (InsufficientBalanceException e) {
            // Catching our specific custom exception and printing a friendly message
            System.out.println("ERROR CAUGHT: " + e.getMessage());
        } finally {
            System.out.println("\nTransaction complete. Thank you for banking with us.");
        }
    }
}