/*
What is an Interface in Abstraction?
An interface takes abstraction to the 100% pure level. It contains only abstract methods (methods with no body) by default. It acts as a strict agreement or contract: "If you want to be a Payment Method, you MUST implement these methods, but how you do it is entirely up to you."
Note: after java 8 interfaces can also have default and private methods
 */
// 1. INTERFACE: The strict contract (100% Abstract)
interface PaymentGateway {
    // All methods in an interface are public and abstract by default
    void processPayment(double amount);
    void printReceipt();
}

// 2. CONCRETE IMPLEMENTATION 1: Credit Card Backend
class CreditCardPayment implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Connecting to Visa/Mastercard secure gateway...");
        System.out.println("Deducted $" + amount + " via Credit Card.");
    }

    @Override
    public void printReceipt() {
        System.out.println("Generating digital receipt for Credit Card transaction.");
    }
}

// 3. CONCRETE IMPLEMENTATION 2: PayPal Backend
class PayPalPayment implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Redirecting to PayPal secure token API...");
        System.out.println("Deducted $" + amount + " via PayPal Wallet.");
    }

    @Override
    public void printReceipt() {
        System.out.println("Generating digital receipt for PayPal transaction.");
    }
}

// 4. THE FOOD APP CHECKOUT SERVICE
public class FoodAppCheckout {
    public static void main(String[] args) {
        // Using the interface reference to achieve 100% abstraction
        PaymentGateway paymentMethod = new PayPalPayment(); // Can easily swap to new CreditCardPayment()

        paymentMethod.processPayment(45.50);
        paymentMethod.printReceipt();
    }
}