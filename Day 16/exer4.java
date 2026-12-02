import java.util.Scanner;
@FunctionalInterface
interface Payment {

    void pay(double amount);

    static void paymentInfo() {
        System.out.println("Welcome to Online Payment System");
    }

    default void receipt() {
        System.out.println("Payment receipt generated successfully");
    }
}

public class exer4 {
    public static void main(String[] args) {

        Payment.paymentInfo();
        System.out.println();

        Payment credit = (amount) ->
            System.out.println("Credit Card Payment: Rs. " + amount);

        credit.pay(5000);
        credit.receipt();
        System.out.println();

        Payment upi = (amount) ->
            System.out.println("UPI Payment: Rs. " + amount);

        upi.pay(2000);
        upi.receipt();
        System.out.println();

        Payment netbanking = (amount) ->
            System.out.println("Net Banking Payment: Rs. " + amount);

        netbanking.pay(10000);
        netbanking.receipt();
    }
} 