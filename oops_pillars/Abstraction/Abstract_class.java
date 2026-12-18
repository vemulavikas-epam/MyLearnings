/*
The Scenario: Payment Gateway Abstraction
When a customer orders food on your app, they reach the checkout screen and click "Pay Now".

What the user sees (The Abstract View): A simple button that says "Pay $20". The user doesn't care whether the money goes through Stripe, PayPal, or Google Pay. They just want the payment processed safely.
What is hidden (The Complex Implementation): The underlying API calls, cryptographic token generation, bank server handshakes, error handling, and fraud detection.

 */
// 1. ABSTRACT CLASS / INTE The abstract contract
abstract class PaymentGateway {
    // Abstract method (Hides complex backend logic)
    abstract void processPayment(double amount);

    // Regular method shared by all payments
    public void printReceipt() {
        System.out.println("Generating digital receipt and sending email to customer.");
    }
}

// 2. CONCRETE IMPLEMENTATION 1: Credit Card Backend
class CreditCardPayment extends PaymentGateway {
    @Override
    void processPayment(double amount) {
        System.out.println("Connecting to Visa/Mastercard secure gateway...");
        System.out.println("Deducted $" + amount + " via Credit Card.");
    }
}

// 3. CONCRETE IMPLEMENTATION 2: PayPal Backend
class PayPalPayment extends PaymentGateway {
    @Override
    void processPayment(double amount) {
        System.out.println("Redirecting to PayPal secure token API...");
        System.out.println("Deducted $" + amount + " via PayPal Wallet.");
    }
}

// 4. THE FOOD APP CHECKOUT SERVICE
public class FoodAppCheckout {
    public static void main(String[] args) {
        // The app checkout doesn't need to know if it's Credit Card or PayPal!
        // It just interacts with the abstract 'PaymentGateway' type.

        PaymentGateway paymentMethod = new CreditCardPayment(); // Or new PayPalPayment()

        paymentMethod.processPayment(45.50); // Hides complex gateway logic
        paymentMethod.printReceipt();        // Shared feature
    }
}