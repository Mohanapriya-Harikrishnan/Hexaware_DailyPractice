import java.util.Scanner;
interface Payment
{
    void pay(double amount);
    void displayPaymentDetails();
}

class CreditCardPayment implements Payment
{
    double amount;
    double charges;
    double totalAmount;

    public void pay(double amount)
    {
        this.amount = amount;
        charges = amount * 0.02;
        totalAmount = amount + charges;
    }

    public void displayPaymentDetails()
    {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Charges: " + charges);
        System.out.println("Total: " + totalAmount);
    }
}

class UPIPayment implements Payment
{
    double amount;
    double charges;
    double totalAmount;

    public void pay(double amount)
    {
        this.amount = amount;
        charges = 0;
        totalAmount = amount + charges;
    }

    public void displayPaymentDetails()
    {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Charges: " + charges);
        System.out.println("Total: " + totalAmount);
    }
}

class NetBankingPayment implements Payment
{
    double amount;
    double charges;
    double totalAmount;

    public void pay(double amount)
    {
        this.amount = amount;
        charges = amount * 0.01;
        totalAmount = amount + charges;
    }

    public void displayPaymentDetails()
    {
        System.out.println("Net Banking Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Charges: " + charges);
        System.out.println("Total: " + totalAmount);
    }
}

public class exer1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Payment p = null;

        System.out.println("===== PAYMENT MENU =====");
        System.out.println("1. Credit Card Payment");
        System.out.println("2. UPI Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        switch(choice)
        {
            case 1:
                p = new CreditCardPayment();
                break;

            case 2:
                p = new UPIPayment();
                break;

            case 3:
                p = new NetBankingPayment();
                break;

            default:
                System.out.println("Invalid Choice");
        }

        if(p != null && amount > 0)
        {
            p.pay(amount);
            p.displayPaymentDetails();
        }
        else if(p != null)
        {
            System.out.println("Invalid Amount");
        }

        
    }
}

